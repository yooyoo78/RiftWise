package com.riftwise.app.domain

import com.riftwise.app.data.model.Lane

/** A scanned champion with the lanes it is known to play, in preference order. */
data class ScanLaneCandidate(
  val championId: String,
  val playableLanes: List<Lane> = emptyList(),
)

/** One champion on the confirm screen with its guessed (or user-chosen) lane; null = unassigned. */
data class ScanLaneSlot(
  val championId: String,
  val lane: Lane?,
)

/**
 * Lane assignment shown on the post-scan confirm screen. [myLane] is authoritative for the user's
 * own champion; allies never take it. Lanes are unique within a team, and a lane that cannot be
 * guessed is left null so the user can fix it before confirming.
 */
data class ScanLaneAssignment(
  val myChampionId: String?,
  val myLane: Lane?,
  val myLaneSource: ScanLaneSource,
  val allies: List<ScanLaneSlot>,
  val enemies: List<ScanLaneSlot>,
) {
  val unassignedAllyIds: List<String>
    get() = allies.filter { it.lane == null }.map { it.championId }

  val unassignedEnemyIds: List<String>
    get() = enemies.filter { it.lane == null }.map { it.championId }

  /** The roster can be sent once the user's own lane is known. */
  val canConfirm: Boolean
    get() = myLane != null

  fun allyLaneOf(championId: String): Lane? = allies.firstOrNull { it.championId == championId }?.lane

  fun enemyLaneOf(championId: String): Lane? = enemies.firstOrNull { it.championId == championId }?.lane
}

enum class ScanLaneSource {
  USER,
  AI,
  CHAMPION_DEFAULT,
  NONE,
}

/** Pure lane-resolution rules for captured rosters (no Android dependencies). */
object ScanLaneResolver {

  /** The user's lane always wins over the AI guess; the champion's main lane is the last fallback. */
  fun resolveMyLane(
    userLane: Lane?,
    aiLane: Lane?,
    championLanes: List<Lane>,
  ): Pair<Lane?, ScanLaneSource> =
    when {
      userLane != null -> userLane to ScanLaneSource.USER
      aiLane != null -> aiLane to ScanLaneSource.AI
      championLanes.isNotEmpty() -> championLanes.first() to ScanLaneSource.CHAMPION_DEFAULT
      else -> null to ScanLaneSource.NONE
    }

  /**
   * Guesses one unique lane per champion from their playable lanes. Most-constrained champions are
   * placed first; lanes in [reserved] are never handed out; champions whose lanes are all taken
   * stay unassigned (null). Output keeps the input order.
   */
  fun assignTeam(
    team: List<ScanLaneCandidate>,
    reserved: Set<Lane> = emptySet(),
  ): List<ScanLaneSlot> {
    val unique = team.distinctBy { it.championId }
    val taken = reserved.toMutableSet()
    val result = LinkedHashMap<String, Lane?>()
    unique
      .withIndex()
      .sortedWith(
        compareBy<IndexedValue<ScanLaneCandidate>>(
          { v -> v.value.playableLanes.count { it !in reserved }.let { if (it == 0) Int.MAX_VALUE else it } },
          { it.index },
        )
      )
      .forEach { (_, candidate) ->
        val lane = candidate.playableLanes.firstOrNull { it !in taken }
        if (lane != null) taken += lane
        result[candidate.championId] = lane
      }
    return unique.map { ScanLaneSlot(it.championId, result[it.championId]) }
  }

  fun resolve(
    myChampion: ScanLaneCandidate?,
    userLane: Lane?,
    aiLane: Lane?,
    allies: List<ScanLaneCandidate>,
    enemies: List<ScanLaneCandidate>,
  ): ScanLaneAssignment {
    val (myLane, source) = resolveMyLane(userLane, aiLane, myChampion?.playableLanes.orEmpty())
    val myId = myChampion?.championId
    val otherAllies = allies.filter { it.championId != myId }.take(4)
    val allyIds = otherAllies.map { it.championId }.toSet() + setOfNotNull(myId)
    val cleanEnemies = enemies.filter { it.championId !in allyIds }.take(5)
    return ScanLaneAssignment(
      myChampionId = myId,
      myLane = myLane,
      myLaneSource = source,
      allies = assignTeam(otherAllies, reserved = setOfNotNull(myLane)),
      enemies = assignTeam(cleanEnemies),
    )
  }

  /**
   * Sets [championId]'s lane inside one team. If another member already holds [newLane], the two
   * swap (the other member takes the edited champion's previous lane, or becomes unassigned), so a
   * team never shows a duplicate lane. Lanes in [reserved] are rejected and leave the team unchanged.
   */
  fun reassign(
    team: List<ScanLaneSlot>,
    championId: String,
    newLane: Lane?,
    reserved: Set<Lane> = emptySet(),
  ): List<ScanLaneSlot> {
    val target = team.firstOrNull { it.championId == championId } ?: return team
    if (newLane != null && newLane in reserved) return team
    if (target.lane == newLane) return team
    val previous = target.lane
    return team.map { slot ->
      when {
        slot.championId == championId -> slot.copy(lane = newLane)
        newLane != null && slot.lane == newLane ->
          slot.copy(lane = previous?.takeUnless { it in reserved })
        else -> slot
      }
    }
  }

  fun reassignAlly(assignment: ScanLaneAssignment, championId: String, newLane: Lane?): ScanLaneAssignment =
    assignment.copy(
      allies = reassign(assignment.allies, championId, newLane, reserved = setOfNotNull(assignment.myLane))
    )

  fun reassignEnemy(assignment: ScanLaneAssignment, championId: String, newLane: Lane?): ScanLaneAssignment =
    assignment.copy(enemies = reassign(assignment.enemies, championId, newLane))

  /**
   * The user picks their own lane (always overrides the AI guess). An ally holding that lane moves to
   * the user's previous lane, or becomes unassigned when there was none.
   */
  fun overrideMyLane(assignment: ScanLaneAssignment, lane: Lane): ScanLaneAssignment {
    val previous = assignment.myLane
    val allies =
      assignment.allies.map { slot -> if (slot.lane == lane) slot.copy(lane = previous) else slot }
    return assignment.copy(myLane = lane, myLaneSource = ScanLaneSource.USER, allies = allies)
  }
}
