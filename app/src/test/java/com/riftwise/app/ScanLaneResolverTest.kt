package com.riftwise.app

import com.riftwise.app.data.model.Lane
import com.riftwise.app.domain.ScanLaneCandidate
import com.riftwise.app.domain.ScanLaneResolver
import com.riftwise.app.domain.ScanLaneSlot
import com.riftwise.app.domain.ScanLaneSource
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ScanLaneResolverTest {

  private fun c(id: String, vararg lanes: Lane) = ScanLaneCandidate(id, lanes.toList())

  @Test
  fun `user lane overrides AI guess and champion default`() {
    val (lane, source) = ScanLaneResolver.resolveMyLane(Lane.SUPPORT, Lane.MID, listOf(Lane.DRAGON))
    assertEquals(Lane.SUPPORT, lane)
    assertEquals(ScanLaneSource.USER, source)
  }

  @Test
  fun `AI lane is used when user gave none, then champion main lane, then unassigned`() {
    assertEquals(Lane.MID to ScanLaneSource.AI, ScanLaneResolver.resolveMyLane(null, Lane.MID, listOf(Lane.BARON)))
    assertEquals(
      Lane.BARON to ScanLaneSource.CHAMPION_DEFAULT,
      ScanLaneResolver.resolveMyLane(null, null, listOf(Lane.BARON, Lane.MID)),
    )
    assertEquals(null to ScanLaneSource.NONE, ScanLaneResolver.resolveMyLane(null, null, emptyList()))
  }

  @Test
  fun `resolve keeps user lane for me even when AI detected another lane`() {
    val result =
      ScanLaneResolver.resolve(
        myChampion = c("ahri", Lane.MID),
        userLane = Lane.BARON,
        aiLane = Lane.MID,
        allies = listOf(c("ahri", Lane.MID), c("garen", Lane.BARON), c("lux", Lane.MID, Lane.SUPPORT)),
        enemies = emptyList(),
      )
    assertEquals(Lane.BARON, result.myLane)
    assertEquals(ScanLaneSource.USER, result.myLaneSource)
    // My champion is not listed among the other allies.
    assertFalse(result.allies.any { it.championId == "ahri" })
    // Allies never take my lane: Garen (BARON only) is left for the user to fix.
    assertNull(result.allyLaneOf("garen"))
    assertTrue("garen" in result.unassignedAllyIds)
    assertEquals(Lane.MID, result.allyLaneOf("lux"))
    assertTrue(result.canConfirm)
  }

  @Test
  fun `team assignment never produces duplicate lanes and places constrained champions first`() {
    val slots =
      ScanLaneResolver.assignTeam(
        listOf(
          c("flex", Lane.MID, Lane.BARON),
          c("mid_only", Lane.MID),
          c("jg", Lane.JUNGLE),
          c("adc", Lane.DRAGON),
          c("sup", Lane.SUPPORT, Lane.MID),
        )
      )
    // Output order matches input order.
    assertEquals(listOf("flex", "mid_only", "jg", "adc", "sup"), slots.map { it.championId })
    assertEquals(Lane.MID, slots[1].lane)
    assertEquals(Lane.BARON, slots[0].lane)
    assertEquals(Lane.SUPPORT, slots[4].lane)
    val lanes = slots.mapNotNull { it.lane }
    assertEquals(lanes.size, lanes.toSet().size)
  }

  @Test
  fun `champions without a free or known lane stay unassigned`() {
    val slots =
      ScanLaneResolver.assignTeam(
        listOf(c("a", Lane.MID), c("b", Lane.MID), c("unknown")),
      )
    assertEquals(Lane.MID, slots[0].lane)
    assertNull(slots[1].lane)
    assertNull(slots[2].lane)
  }

  @Test
  fun `reassigning to a lane held by a teammate swaps them instead of duplicating`() {
    val team =
      listOf(ScanLaneSlot("a", Lane.MID), ScanLaneSlot("b", Lane.DRAGON), ScanLaneSlot("c", null))
    val swapped = ScanLaneResolver.reassign(team, "a", Lane.DRAGON)
    assertEquals(Lane.DRAGON, swapped.first { it.championId == "a" }.lane)
    assertEquals(Lane.MID, swapped.first { it.championId == "b" }.lane)

    // An unassigned champion taking a held lane leaves the previous holder unassigned.
    val fromNull = ScanLaneResolver.reassign(team, "c", Lane.MID)
    assertEquals(Lane.MID, fromNull.first { it.championId == "c" }.lane)
    assertNull(fromNull.first { it.championId == "a" }.lane)
    val lanes = fromNull.mapNotNull { it.lane }
    assertEquals(lanes.size, lanes.toSet().size)
  }

  @Test
  fun `allies cannot take my lane and enemies are independent`() {
    val assignment =
      ScanLaneResolver.resolve(
        myChampion = c("me", Lane.MID),
        userLane = Lane.MID,
        aiLane = null,
        allies = listOf(c("ally", Lane.BARON)),
        enemies = listOf(c("enemy_mid", Lane.MID)),
      )
    val rejected = ScanLaneResolver.reassignAlly(assignment, "ally", Lane.MID)
    assertEquals(Lane.BARON, rejected.allyLaneOf("ally"))
    // Enemies may hold the same lane as me (their own team).
    assertEquals(Lane.MID, assignment.enemyLaneOf("enemy_mid"))
    val enemyEdit = ScanLaneResolver.reassignEnemy(assignment, "enemy_mid", Lane.JUNGLE)
    assertEquals(Lane.JUNGLE, enemyEdit.enemyLaneOf("enemy_mid"))
  }

  @Test
  fun `overriding my lane moves the ally that held it to my previous lane`() {
    val assignment =
      ScanLaneResolver.resolve(
        myChampion = c("me", Lane.MID, Lane.BARON),
        userLane = null,
        aiLane = Lane.MID,
        allies = listOf(c("top", Lane.BARON)),
        enemies = emptyList(),
      )
    assertEquals(ScanLaneSource.AI, assignment.myLaneSource)
    val overridden = ScanLaneResolver.overrideMyLane(assignment, Lane.BARON)
    assertEquals(Lane.BARON, overridden.myLane)
    assertEquals(ScanLaneSource.USER, overridden.myLaneSource)
    assertEquals(Lane.MID, overridden.allyLaneOf("top"))
  }

  @Test
  fun `enemies that also appear as allies are dropped and teams are capped`() {
    val assignment =
      ScanLaneResolver.resolve(
        myChampion = c("me", Lane.MID),
        userLane = Lane.MID,
        aiLane = null,
        allies = listOf(c("a1"), c("a2"), c("a3"), c("a4"), c("a5")),
        enemies = listOf(c("a1"), c("e1"), c("e2"), c("e3"), c("e4"), c("e5"), c("e6")),
      )
    assertEquals(4, assignment.allies.size)
    assertEquals(listOf("e1", "e2", "e3", "e4", "e5"), assignment.enemies.map { it.championId })
  }

  @Test
  fun `cannot confirm without my lane`() {
    val assignment =
      ScanLaneResolver.resolve(
        myChampion = null,
        userLane = null,
        aiLane = null,
        allies = emptyList(),
        enemies = listOf(c("e1", Lane.MID)),
      )
    assertFalse(assignment.canConfirm)
  }
}
