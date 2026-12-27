package com.riftwise.app.data.model

import java.net.URLEncoder
import java.time.LocalDate
import java.time.temporal.ChronoUnit

// ============================================================================
// A1 — Per-Ability Pro Tips
// ============================================================================

object AbilityTipResolver {
  private val CURATED_TIPS: Map<String, Map<String, Pair<String, String>>> =
    mapOf(
      "ahri" to
        mapOf(
          "P" to ("คอยดูแถบสแต็ก Essence Theft ใต้หลอดมานา พอครบ 3 สแต็กให้ใช้สกิลโดนศัตรูเพื่อฮีลแลกเลือด" to "Track Essence Theft stacks under the mana bar; cast on an enemy at 3 stacks to heal during trades."),
          "1" to ("เล็ง Orb ที่ปลายระยะเพื่อให้โดนทั้งขาไปและขากลับ (True Damage) ใช้ Flash/R ดึงวิถีขากลับได้" to "Aim Q at max range to land both out and return true damage; reposition with Flash/R to bend the return path."),
          "2" to ("กด Charm ก่อนเสมอเพื่อให้ลูกไฟ Fox-Fire ทั้ง 3 ลูกพุ่งล็อกเป้าหมายเดียวกัน และใช้ความเร็วเดินหลบสกิล" to "Land Charm first so all 3 Fox-Fires lock onto the same target; use the MS burst to dodge skillshots."),
          "3" to ("อย่ารีบยิง Charm กลางเวฟมินเนียน รอจังหวะหรือยิงจากพุ่มไม้/หมอกสงครามเพื่อล็อกเป้าให้ชัวร์" to "Hold Charm until minions clear; cast from fog of war or brush to reduce enemy reaction time."),
          "4" to ("ไม่จำเป็นต้องใช้ Dash ทั้ง 3 ครั้งรวด เก็บไว้หลบสกิลสำคัญหรือไล่เก็บคิลเพื่อรีเซ็ตชาร์จ" to "Save Spirit Rush charges to dodge key spells or secure takedowns that extend the recast window."),
        ),
      "yasuo" to
        mapOf(
          "P" to ("รักษาเกราะ Flow ให้เต็มก่อนเข้าเทรด และใช้จังหวะ E+Q3 ลอยตัวเพื่อกด R ฟรี" to "Wait for Flow shield before trading; knock up via E+Q3 for a guaranteed ult window."),
          "1" to ("แทรกโจมตีปกติระหว่าง Q เพื่อเพิ่ม DPS สูงสุด และเก็บ Q3 ข่มคู่เลน" to "Weave auto-attacks between Q casts and hold Q3 tornado to zone the opponent off minions."),
          "2" to ("ใช้ Wind Wall บล็อกสกิลหลักของศัตรู (เช่น Ult/CC) อย่าใช้เปลืองกับสกิล Poke ทั่วไป" to "Save Wind Wall for high-value projectiles (CC/ults) rather than routine poke."),
          "3" to ("ไถลมินเนียนเป็นรูปสามเหลี่ยมเพื่อเข้าเทรดและถอยออกให้พ้นระยะสกิลศัตรู" to "Dash through minions in a triangle pattern to trade and exit before enemies retaliate."),
          "4" to ("กด R ท้ายจังหวะลอยตัวเพื่อเพิ่มเวลา CC สูงสุด และยืนระยะห่างจากป้อมอัตโนมัติ" to "Delay Ult slightly before enemies land to maximize airborne CC duration."),
        ),
      "zed" to
        mapOf(
          "P" to ("ใช้จังหวะศัตรูเลือดต่ำกว่า 50% โจมตีปกติปิดคอมโบเพื่อทำดาเมจโบนัส" to "Always weave an auto-attack once enemies drop below 50% HP to proc Contempt for the Weak."),
          "2" to ("คอมโบ W+E+Q เก็บพลังไว้ในเลน แต่ถ้าไม่มี W ต้องเล่นถอยทันทีเพราะเสียทางหนี" to "Use W+E+Q to poke safely; play back immediately while W is on cooldown since it is your escape."),
          "4" to ("กด R เพื่อหลบ CC หรือ Burst ของศัตรู จากนั้นโยน Q 3 ดาวให้โดนแม่นก่อนกด R2 กลับเงา" to "Use Ult untargetability to dodge key CC/burst, land triple Q shurikens, then snap back safely."),
        ),
      "leesin" to
        mapOf(
          "P" to ("ตีปกติ 2 ครั้งหลังใช้สกิลทุกครั้งเพื่อคืน Energy และเคลียร์ป่าเร็วที่สุด" to "Weave 2 auto-attacks after every ability to refund energy and maximize jungle clear speed."),
          "1" to ("อย่าเปิดด้วย Q1 ในไฟต์ตรง ๆ เดินหรือ W เข้าไปเตะ/สโลว์ก่อนแล้วค่อยปิดด้วย Q2" to "Walk or W in first when possible; holding Q makes it much easier to land and chase Flash."),
          "4" to ("เตะ Kick-Flash (R+Flash) เพื่อส่งตัวแครี่ศัตรูกลับมาให้ทีมรุม" to "Buffer R then Flash behind the target to execute a reliable Insec kick back into your team."),
        ),
      "smolder" to
        mapOf(
          "P" to ("เน้นเก็บสแต็กจากมินเนียนและ poke ให้ถึงจุดเปลี่ยน 25 / 125 / 225 เพื่อปลดล็อก Execute" to "Prioritize steady stacking via last-hits and pokes toward the 25 / 125 / 225 thresholds."),
          "1" to ("ใช้ Q ลาสมินเนียนหลายตัวพร้อมกันเมื่อถึง 125 สแต็ก และยิงใส่ศัตรูที่ยืนชิดเวฟ" to "Line up Q splashes after 125 stacks to farm waves fast and poke enemies standing close."),
          "3" to ("เก็บ E ไว้หนีการล้วงหรือข้ามกำแพง อย่าใช้พุ่งเข้าไปตรง ๆ ในไฟต์ทีม" to "Save E to escape dives or cross walls instead of flying forward into enemy CC."),
        ),
      "ezreal" to
        mapOf(
          "1" to ("ใช้ Q โดนเป้าบ่อย ๆ เพื่อลดคูลดาวน์สกิลอื่นทั้งหมด รวมถึง E และ Ult" to "Land Q consistently to reduce all other cooldowns, including your E escape and Ult."),
          "2" to ("ปา W ใส่เป้าหมายก่อนยิง Q หรือโจมตีปกติเพื่อระเบิดดาเมจโบนัสและคืนมานา" to "Tag enemies or turrets with W before Q or auto-attacking to detonate bonus damage and refund mana."),
          "3" to ("เก็บ E ไว้หลบสกิล CC หลักของศัตรู อย่า Arcane Shift เข้ากลางไฟต์ถ้ายังไม่เห็นสกิลสำคัญออก" to "Hold E to dodge key CC; never Arcane Shift forward while enemy engage tools are up."),
        ),
      "lux" to
        mapOf(
          "P" to ("แทรกโจมตีปกติหลังโดนสกิลเพื่อระเบิดเครื่องหมาย Illumination ช่วงต้นเกม" to "Weave an auto-attack after landing spells early to detonate Illumination passive."),
          "1" to ("ยิง Q ทะลุมินเนียน 1 ตัวเพื่อจับศัตรูที่ยืนหลังเวฟแบบไม่ทันตั้งตัว" to "Thread Q through a single minion to snare enemies standing behind the wave off guard."),
          "3" to ("เก็บ E เปิดวิสัยทัศน์เช็กพุ่มไม้ก่อนเดินเข้าพื้นที่มืดเสมอ" to "Throw E into unwarded brush to scout safely before face-checking."),
        ),
      "darius" to
        mapOf(
          "P" to ("รีบเก็บ 5 สแต็ก Hemorrhage ด้วย AA→W→Q เพื่อปลดล็อก Noxian Might ก่อนกด Ult" to "Stack 5 bleeds fast via AA→W→Q to unlock Noxian Might before executing with Ult."),
          "1" to ("ใช้ W สโลว์ก่อนแล้วถอยระยะให้ขอบนอกของ Q ฟันโดนเพื่อฮีลและทำดาเมจสูงสุด" to "Slow with W and step back so the outer blade of Q hits for full damage and heal."),
          "3" to ("เก็บ E ไว้ดึงตอนศัตรูพยายามเดินหนีหรือขัดสกิล Dash ของคู่เลน" to "Hold E to cancel enemy dashes or pull targets right as they try to disengage."),
        ),
      "thresh" to
        mapOf(
          "2" to ("โยน Lantern ช่วยเพื่อนที่ถูกล้วงหรือดึงตัวป่าเข้ามาแก๊งค์แบบไม่ติด Ward" to "Use Lantern to save overextended allies or pull your jungler in for surprise ganks."),
          "3" to ("ใช้ E (Flay) ผลักขัดจังหวะ Dash และสโลว์ก่อนปา Q จะจับแม่นกว่าปา Q ตรง ๆ" to "Open with E flay to slow and interrupt dashes—it makes landing Q dramatically easier."),
        ),
      "caitlyn" to
        mapOf(
          "2" to ("วางกับดัก W ใต้ CC ของซัพพอร์ตหรือแนวป้อมศัตรูเพื่อบังคับช่องเดินและยิง Headshot ฟรี" to "Chain traps under ally CC or along turret choke points for guaranteed Headshots."),
          "3" to ("ใช้ E+Q พร้อมกัน (animation cancel) ขณะถอยหลังเพื่อเพิ่มดาเมจและรักษาระยะปลอดภัย" to "Cast E+Q while retreating to cancel animation time and keep safe spacing."),
        ),
      "jinx" to
        mapOf(
          "1" to ("สลับเป็นจรวด (Q) เมื่อต้องยิงระยะไกลหรือเคลียร์เวฟ และสลับปืนกลเมื่อดวลเป้าเดี่ยวระยะใกล้" to "Toggle rockets for long-range teamfight splash and minigun for single-target DPS."),
          "3" to ("วางกับดัก E ปิดทางเข้าหรือใต้เท้าตัวเองเวลาโดนล้วง ไม่ใช่ปาใส่แนวหน้าเปล่า ๆ" to "Place E traps defensively under your feet against divers or to chain ally CC."),
        ),
      "vayne" to
        mapOf(
          "1" to ("ใช้ Q กลิ้งออกข้างเพื่อหลบสกิลและรีเซ็ตการโจมตีปกติ ไม่ควรกลิ้งพุ่งเข้าหาศัตรูตรง ๆ" to "Tumble sideways to dodge skillshots and reset autos instead of rolling straight in."),
          "3" to ("เก็บ E (Condemn) ไว้ตอกศัตรูติดกำแพงหรือผลักนักฆ่าที่พุ่งเข้าประชิดตัว" to "Save E for wall stuns or to knock back diving bruisers and assassins."),
        ),
      "akali" to
        mapOf(
          "2" to ("ใช้ม่านควัน W รีเซ็ตพลังงานและหลบเป้าล็อก แต่ระวังสกิลเปิดวิสัยทัศน์ของศัตรู" to "Drop W shroud to restore energy and reset trades while avoiding True Sight skills."),
          "3" to ("ปา E ใส่ม่านควัน W ได้เพื่อใช้เป็นจุดยึดกลับมาหนีหรือสลับมุมเข้าไฟต์" to "You can mark your own W shroud with E to create a quick escape anchor."),
        ),
    )

  fun tipFor(champion: ChampionData, ability: AbilityInfo, lang: AppLanguage): String {
    val slotKey =
      when (ability.slot.uppercase()) {
        "P", "PASSIVE" -> "P"
        "Q", "1" -> "1"
        "W", "2" -> "2"
        "E", "3" -> "3"
        "R", "4", "ULT" -> "4"
        else -> ability.slot.uppercase()
      }
    CURATED_TIPS[champion.id.lowercase()]?.get(slotKey)?.let { (th, en) ->
      return if (lang == AppLanguage.TH) th else en
    }

    val isTh = lang == AppLanguage.TH
    val primaryRole = champion.primaryRole
    return when (slotKey) {
      "P" ->
        if (isTh) "คอยสังเกตจังหวะ Passive พร้อมใช้งานก่อนเปิดเทรดในเลนหรือเริ่มเคลียร์แคมป์"
        else "Track your Passive readiness before taking trades in lane or starting camp clears."
      "1" ->
        if (primaryRole == ChampionRole.MARKSMAN || primaryRole == ChampionRole.MAGE) {
          if (isTh) "ใช้เป็นสกิลหลักในการตอดเลือดและเคลียร์เวฟ พยายามเล็งโดนทั้งศัตรูและมินเนียน"
          else "Primary poke and waveclear tool; look for angles hitting both the enemy and wave."
        } else {
          if (isTh) "แทรกการโจมตีปกติก่อนหรือหลังสกิลนี้เพื่อรีดดาเมจและโปรกรูนให้คุ้มที่สุด"
          else "Weave an auto-attack around this cast to maximize trade damage and rune procs."
        }
      "2" ->
        if (champion.sustainRating >= 7 || champion.tankinessRating >= 7) {
          if (isTh) "เก็บไว้รับจังหวะ Burst ของศัตรูหรือใช้กดดันตอนเลือดแลกกันกลางเวฟ"
          else "Hold for enemy burst windows or use it to win extended trades inside the wave."
        } else {
          if (isTh) "ใช้ควบคู่กับสกิลหลักเพื่อเร่งความเสียหายหรือคุมจังหวะเดินเข้า-ออกในไฟต์"
          else "Pair with your main ability to amplify trades or control spacing in skirmishes."
        }
      "3" ->
        if (champion.mobilityRating >= 7 || champion.ccRating >= 7) {
          if (isTh) "สกิลนี้เป็นตัวตัดสินไฟต์และทางหนี หากใช้พลาดให้ถอยรอคูลดาวน์ก่อนเล่นดุดัน"
          else "Key playmaking/escape tool; play cautiously whenever this ability is on cooldown."
        } else {
          if (isTh) "ใช้ปิดช่องทางหนีหรือตัดจังหวะเดินของศัตรูตอนทีมกำลังเข้าบุก"
          else "Use to cut off escape routes or punish overextended enemies during team pushes."
        }
      "4" ->
        if (isTh) "กดใช้ในจังหวะสำคัญของทีมไฟต์หรือออบเจกทีฟ อย่าเสีย Ult ฟรีเมื่อศัตรูยังมีทางหนีหลัก"
        else "Commit around key teamfights and objectives; avoid wasting Ult while enemy escapes are up."
      else ->
        if (isTh) "ประสานจังหวะสกิลนี้ร่วมกับคอมโบหลักเพื่อประสิทธิภาพสูงสุด"
        else "Sequence this ability inside your core combo for maximum impact."
    }
  }
}

// ============================================================================
// A2 — Explicit "Replace X → Y" Situational Item & Rune/Keystone Swaps
// ============================================================================

data class SituationalItemSwap(
  val conditionTh: String,
  val conditionEn: String,
  val replaceSlotLabelTh: String,
  val replaceSlotLabelEn: String,
  val removeItemId: String,
  val putItemId: String,
  val reasonTh: String,
  val reasonEn: String,
)

data class SituationalRuneSwap(
  val slotLabelTh: String,
  val slotLabelEn: String,
  val removeRuneId: String,
  val putRuneId: String,
  val conditionTh: String,
  val conditionEn: String,
)

object SituationalSwapResolver {
  fun itemSwapsFor(champion: ChampionData, laneLoadout: ResolvedLaneLoadout): List<SituationalItemSwap> {
    val flexItem = laneLoadout.coreItemIds.lastOrNull() ?: laneLoadout.coreItemIds.firstOrNull().orEmpty()
    val defItem = laneLoadout.coreItemIds.getOrNull(3) ?: flexItem
    val isAp = champion.damageType == DamageType.AP
    val isTankOrSup = champion.primaryRole == ChampionRole.TANK || champion.primaryRole == ChampionRole.SUPPORT

    return buildList {
      if (isTankOrSup) {
        add(
          SituationalItemSwap(
            conditionTh = "เจอทีมฮีล / ดูดเลือด",
            conditionEn = "vs Heavy Healing",
            replaceSlotLabelTh = "สลับช่องท้าย",
            replaceSlotLabelEn = "Swap late slot",
            removeItemId = flexItem,
            putItemId = "thornmail",
            reasonTh = "ตัดฮีลศัตรูทันทีเมื่อโดนโจมตีปกติ พร้อมเพิ่มเกราะป้องกัน AD",
            reasonEn = "Applies Grievous Wounds when struck while boosting armor vs AD carries.",
          )
        )
        add(
          SituationalItemSwap(
            conditionTh = "เจอเบิร์สเวทหนัก",
            conditionEn = "vs Heavy AP Burst",
            replaceSlotLabelTh = "สลับช่องกันเวท",
            replaceSlotLabelEn = "Swap MR slot",
            removeItemId = defItem,
            putItemId = "kaenic_rookern",
            reasonTh = "ได้โล่กันเวทขนาดใหญ่ ลดโอกาสโดนโป๊กหรือเบิร์สตายก่อนเปิดไฟต์",
            reasonEn = "Grants a large magic shield to survive poke and burst before engaging.",
          )
        )
      } else if (isAp) {
        add(
          SituationalItemSwap(
            conditionTh = "เจอทีมโล่หนา",
            conditionEn = "vs Big Shields",
            replaceSlotLabelTh = "สลับชิ้นเจาะ/ท้าย",
            replaceSlotLabelEn = "Swap flex slot",
            removeItemId = flexItem,
            putItemId = "oceanids_trident",
            reasonTh = "ลดประสิทธิภาพโล่ศัตรูลงอย่างชัดเจน เหมาะเจอ Lulu/Sett/Barrier",
            reasonEn = "Cuts enemy shield value significantly against enchanters and Barrier.",
          )
        )
        add(
          SituationalItemSwap(
            conditionTh = "เจอทีมฮีลแรง",
            conditionEn = "vs Heavy Healing",
            replaceSlotLabelTh = "สลับชิ้นท้าย",
            replaceSlotLabelEn = "Swap flex slot",
            removeItemId = flexItem,
            putItemId = "morellonomicon",
            reasonTh = "ติดตัดฮีล Grievous Wounds เพื่อคุมไฟต์เจอ Soraka/Mundo/Aatrox",
            reasonEn = "Applies anti-heal reliably against Soraka, Dr. Mundo, or sustain lanes.",
          )
        )
        add(
          SituationalItemSwap(
            conditionTh = "เจอแทงค์ / HP สูง",
            conditionEn = "vs High HP Tanks",
            replaceSlotLabelTh = "สลับชิ้นกลาง-ท้าย",
            replaceSlotLabelEn = "Swap mid/late slot",
            removeItemId = defItem,
            putItemId = "liandrys_torment",
            reasonTh = "เผา HP เป็นเปอร์เซ็นต์ ดีกว่าออกของเบิร์สล้วนใส่แนวหน้าหนา",
            reasonEn = "Deals % max HP burn, outperforming flat burst against frontline tanks.",
          )
        )
        add(
          SituationalItemSwap(
            conditionTh = "เจอล้วง / CC เปิด",
            conditionEn = "vs Divers / Catch CC",
            replaceSlotLabelTh = "สลับชิ้นเอาตัวรอด",
            replaceSlotLabelEn = "Swap defense slot",
            removeItemId = flexItem,
            putItemId = "banshees_veil",
            reasonTh = "โล่กันสกิลช่วยกัน CC เปิดดอกแรก ทำให้ยืนทำดาเมจต่อได้ทันที",
            reasonEn = "Spell shield blocks the opening catch ability so you can keep casting.",
          )
        )
      } else {
        add(
          SituationalItemSwap(
            conditionTh = "เจอฮีล / ดูดเลือด",
            conditionEn = "vs Healing / Sustain",
            replaceSlotLabelTh = "สลับชิ้นเจาะเกราะ",
            replaceSlotLabelEn = "Swap pen slot",
            removeItemId = flexItem,
            putItemId = "mortal_reminder",
            reasonTh = "ได้ทั้งเจาะเกราะเปอร์เซ็นต์และตัดฮีลในชิ้นเดียว คุ้มสุดในไฟต์ยืดเยื้อ",
            reasonEn = "Combines armor penetration and Grievous Wounds in a single slot.",
          )
        )
        add(
          SituationalItemSwap(
            conditionTh = "เจอทีมโล่หนา",
            conditionEn = "vs Heavy Shields",
            replaceSlotLabelTh = "สลับชิ้นดาเมจท้าย",
            replaceSlotLabelEn = "Swap flex slot",
            removeItemId = defItem,
            putItemId = "serpents_fang",
            reasonTh = "ทุบโล่ศัตรูให้แตกก่อนทีมเทสกิลเบิร์สใส่ตัวหลัก",
            reasonEn = "Shreds heavy enemy shields before your team commits burst damage.",
          )
        )
        add(
          SituationalItemSwap(
            conditionTh = "เจอแทงค์ / เกราะหนา",
            conditionEn = "vs Armor Stacking",
            replaceSlotLabelTh = "สลับชิ้นท้าย",
            replaceSlotLabelEn = "Swap late slot",
            removeItemId = flexItem,
            putItemId = "black_cleaver",
            reasonTh = "ช่วยลดเกราะศัตรูให้ทั้งทีมและได้เลือดเสริมความอึดในการยืนไฟต์",
            reasonEn = "Shreds armor for the whole team while adding helpful fight survivability.",
          )
        )
      }
    }
  }

  fun runeSwapsFor(champion: ChampionData, laneLoadout: ResolvedLaneLoadout): List<SituationalRuneSwap> {
    val curKeystone = laneLoadout.keystoneId
    val swapKeystone =
      when (curKeystone) {
        "conqueror" -> "fleet_footwork"
        "electrocute" -> "first_strike"
        "lethal_tempo" -> "empowerment"
        "fleet_footwork" -> "conqueror"
        "grasp_of_the_undying" -> "ice_overlord"
        else -> if (champion.damageType == DamageType.AP) "arcane_comet" else "fleet_footwork"
      }
    val curMinor = laneLoadout.minorRuneIds.getOrNull(1) ?: laneLoadout.minorRuneIds.firstOrNull().orEmpty()
    val swapMinor = if (curMinor == "coup_de_grace") "cut_down" else "bone_plating"
    return listOf(
      SituationalRuneSwap(
        slotLabelTh = "Keystone Swap",
        slotLabelEn = "Keystone Swap",
        removeRuneId = curKeystone,
        putRuneId = swapKeystone,
        conditionTh =
          if (swapKeystone == "fleet_footwork") "เมื่อเจอเลนกดดันหนัก ต้องการฟื้นฟูเลือดและความคล่องตัว"
          else if (swapKeystone == "first_strike") "เมื่อเจอเลนที่โป๊กได้เปรียบและอยากเร่งทองเข้ากลางเกม"
          else "เมื่อต้องปรับจังหวะไฟต์ให้เหมาะกับดราฟต์ศัตรู",
        conditionEn =
          if (swapKeystone == "fleet_footwork") "Take for sustain and mobility against heavy lane poke."
          else if (swapKeystone == "first_strike") "Take when you can poke first to accelerate item spikes."
          else "Alternative keystone when draft requires a different fight tempo.",
      ),
      SituationalRuneSwap(
        slotLabelTh = "Minor Rune Swap",
        slotLabelEn = "Minor Rune Swap",
        removeRuneId = curMinor,
        putRuneId = swapMinor,
        conditionTh =
          if (swapMinor == "cut_down") "เมื่อศัตรูมีแทงค์ HP สูง 2 ตัวขึ้นไป (หมายเหตุ: ไม่เพิ่ม True Damage)"
          else "เมื่อต้องรับดาเมจ Burst ต้นเกมจากนักฆ่าหรือคู่เลนดุดัน",
        conditionEn =
          if (swapMinor == "cut_down") "Take vs 2+ high-HP frontliners (note: does not amp true damage)."
          else "Take to blunt early burst combos from assassins or aggressive laners.",
      ),
    )
  }
}

// ============================================================================
// A3 — 3-Step Quick Play Card & Lv.1–15 Skill Priority Matrix
// ============================================================================

data class SkillLevelCell(val level: Int, val slot: String)

data class QuickPlayStep(
  val number: String,
  val titleTh: String,
  val titleEn: String,
  val detailTh: String,
  val detailEn: String,
)

object SkillPriorityMatrixBuilder {
  /** Converts e.g. "Q > E > W" or "1 > 3 > 2" into a 15-level Wild Rift matrix. */
  fun buildMatrix(skillOrder: String): List<SkillLevelCell> {
    val tokens =
      skillOrder
        .uppercase()
        .split(Regex("[^A-Z0-9]+"))
        .mapNotNull { t ->
          when (t) {
            "1", "Q" -> "Q"
            "2", "W" -> "W"
            "3", "E" -> "E"
            else -> null
          }
        }
        .distinct()
    val first = tokens.getOrElse(0) { "Q" }
    val second = tokens.getOrElse(1) { "E" }
    val third = tokens.getOrElse(2) { "W" }

    val plan =
      listOf(
        1 to first,
        2 to second,
        3 to third,
        4 to first,
        5 to "R",
        6 to first,
        7 to first,
        8 to second,
        9 to "R",
        10 to second,
        11 to second,
        12 to third,
        13 to "R",
        14 to third,
        15 to third,
      )
    return plan.map { (lvl, slot) -> SkillLevelCell(lvl, slot) }
  }

  fun buildQuickPlaySteps(champion: ChampionData, lane: Lane): List<QuickPlayStep> {
    val isJg = lane == Lane.JUNGLE
    return listOf(
      QuickPlayStep(
        number = "01",
        titleTh = if (isJg) "เคลียร์ป่า & เปิดจังหวะ" else "ต้นเกม & ช่วงเลน",
        titleEn = if (isJg) "Clear & Tempo" else "Early Lane",
        detailTh = champion.earlyPlanTh.ifBlank { "ฟาร์มปลอดภัย เก็บเวฟ และเทรดเมื่อสกิลหลักพร้อม" },
        detailEn = champion.earlyPlanEn.ifBlank { "Farm safely, manage wave, and trade when core cooldowns are up." },
      ),
      QuickPlayStep(
        number = "02",
        titleTh = "กลางเกม & ออบเจกทีฟ",
        titleEn = "Mid Game & Objectives",
        detailTh = champion.midPlanTh.ifBlank { "คุมวิสัยทัศน์รอบ Dragon / Herald และเดินเกมร่วมกับทีม" },
        detailEn = champion.midPlanEn.ifBlank { "Control vision around Dragon/Herald and rotate with your team." },
      ),
      QuickPlayStep(
        number = "03",
        titleTh = "ไฟต์ทีมท้ายเกม",
        titleEn = "Late Teamfights",
        detailTh = champion.latePlanTh.ifBlank { "ยืนตำแหน่งปลอดภัย รอ CC หลักศัตรูออกก่อนแล้วค่อยเข้าทำดาเมจเต็มชุด" },
        detailEn = champion.latePlanEn.ifBlank { "Hold good spacing and wait for key enemy CC before committing full damage." },
      ),
    )
  }
}

// ============================================================================
// A4 — Champion Patch History Filter
// ============================================================================

data class ChampionPatchHistoryItem(
  val patchVersion: String,
  val releaseDate: String,
  val targetName: String,
  val changeType: PatchChangeType,
  val detailTh: String,
  val detailEn: String,
  val summaryTh: String,
  val summaryEn: String,
  val sourceLabel: String,
)

object ChampionPatchHistoryHelper {
  fun historyFor(champion: ChampionData, patchNotes: List<PatchNoteData>): List<ChampionPatchHistoryItem> {
    val needles =
      listOf(champion.nameEn, champion.nameTh, champion.id.replace("_", " "))
        .map { it.trim().lowercase() }
        .filter { it.length >= 2 }

    return patchNotes
      .flatMap { note ->
        note.changes
          .filter { ch ->
            val target = ch.targetName.lowercase()
            val detail = "${ch.detailEn} ${ch.detailTh}".lowercase()
            needles.any { n -> target.contains(n) || detail.contains(n) }
          }
          .map { ch ->
            ChampionPatchHistoryItem(
              patchVersion = note.version,
              releaseDate = note.releaseDate,
              targetName = ch.targetName,
              changeType = ch.changeType,
              detailTh = ch.detailTh.ifBlank { ch.detailEn },
              detailEn = ch.detailEn.ifBlank { ch.detailTh },
              summaryTh = note.summaryTh.ifBlank { note.summaryEn },
              summaryEn = note.summaryEn.ifBlank { note.summaryTh },
              sourceLabel = note.sourceLabel,
            )
          }
      }
  }
}

// ============================================================================
// B3 — Jungle Clear, Camp Combo, First Item & 3-Phase Pathing Guide
// ============================================================================

data class JungleChampionGuide(
  val archetypeTh: String,
  val archetypeEn: String,
  val clearRouteTh: String,
  val clearRouteEn: String,
  val campComboTh: String,
  val campComboEn: String,
  val firstItemId: String,
  val firstItemReasonTh: String,
  val firstItemReasonEn: String,
  val earlyFlowTh: String,
  val earlyFlowEn: String,
  val midFlowTh: String,
  val midFlowEn: String,
  val lateFlowTh: String,
  val lateFlowEn: String,
)

object JungleGuideResolver {
  fun buildFor(champion: ChampionData, loadout: ResolvedLaneLoadout): JungleChampionGuide {
    val firstItem = loadout.coreItemIds.firstOrNull() ?: loadout.starterItemId
    val abilities = champion.abilities.filter { it.slot != "P" }
    val ab1 = abilities.getOrNull(0)?.let { "${it.slot} (${it.nameEn})" } ?: "Q"
    val ab2 = abilities.getOrNull(1)?.let { "${it.slot} (${it.nameEn})" } ?: "W"
    val ab3 = abilities.getOrNull(2)?.let { "${it.slot} (${it.nameEn})" } ?: "E"

    val isTankEngage = champion.tankinessRating >= 7 && champion.ccRating >= 7
    val isAssassinBurst = champion.burstRating >= 8 && champion.mobilityRating >= 7
    val isScalingCarry = champion.latePower >= 8 && champion.earlyPower <= 6
    val isApClear = champion.damageType == DamageType.AP

    return when {
      isTankEngage ->
        JungleChampionGuide(
          archetypeTh = "แทงค์เปิดไฟต์ (Tank Engage)",
          archetypeEn = "Tank Engage Jungler",
          clearRouteTh = "Full Clear 4 แคมป์ → ปูแม่น้ำ (Scuttle) → เติมเลนใกล้สุด",
          clearRouteEn = "4-camp Full Clear → Scuttle Crab → Gank closest pushed lane",
          campComboTh = "ลากแคมป์รวมกันแล้วใช้ $ab1 + $ab2 กวาดหมู่ • แทรกโจมตีปกติระหว่างรอคูลดาวน์ • เก็บ Smite ปิดบัฟ",
          campComboEn = "Group camp monsters → $ab1 + $ab2 AoE rotation → weave autos → save Smite to finish buffs.",
          firstItemId = firstItem,
          firstItemReasonTh = "เร่งความเร็วเคลียร์แคมป์และเพิ่มความอึดสำหรับเปิดไฟต์รอบแรก",
          firstItemReasonEn = "Boosts camp clear speed and durability for your first objective skirmish.",
          earlyFlowTh = "เน้นเคลียร์ไวปลอดภัย หลีกเลี่ยงดวล 1v1 กับตัวป่าระยะประชิดที่เก่งต้นเกม เติมเลนที่มี CC ร่วมช่วยจับ",
          earlyFlowEn = "Clear safely and avoid isolated 1v1s vs early duelists; gank lanes with allied CC setup.",
          midFlowTh = "เกาะคุมแม่น้ำก่อน Dragon/Herald เกิด 25 วินาที ยืนรับดาเมจและเปิดไฟต์ให้แครี่ทีมทำดาเมจ",
          midFlowEn = "Anchor river 25s before Dragon/Herald spawns; engage cleanly so carries follow up freely.",
          lateFlowTh = "เช็กพุ่มไม้คู่ซัพพอร์ต รอจังหวะศัตรูรวมตัวเปิด Ult ล็อกตัวหลัก แล้วคอยกันไม่ให้ล้วงหลัง",
          lateFlowEn = "Sweep brush with support, lock high-priority targets with Ult, and peel divers off your ADC.",
        )
      isAssassinBurst ->
        JungleChampionGuide(
          archetypeTh = "นักฆ่า/เบิร์ส (Early Gank & Pick)",
          archetypeEn = "Assassin / Pick Jungler",
          clearRouteTh = "3 แคมป์ไว (Red → Raptors → Blue หรือ Krugs) → Scuttle / Gank Lv.3",
          clearRouteEn = "Fast 3-camp (Red → Raptors → Blue/Krugs) → Scuttle or Level 3 gank",
          campComboTh = "เปิดด้วย $ab1 เข้าแคมป์ → โจมตีปกติ → $ab2 + $ab3 เก็บมอนตัวใหญ่ก่อน • ใช้ Smite ประคองเลือด",
          campComboEn = "Open with $ab1 → auto-attack → $ab2 + $ab3 focusing the large monster; Smite early to stay healthy.",
          firstItemId = firstItem,
          firstItemReasonTh = "เร่งดาเมจเบิร์สให้จบคิลในการแก๊งค์รอบแรกและดันสโนว์บอล",
          firstItemReasonEn = "Spikes burst damage early to convert ganks into a snowball lead.",
          earlyFlowTh = "สอดส่องเลนที่ดันลึก รอศัตรูใช้สกิลหนีก่อนค่อยเข้าจากมุมอับ (พุ่มไม้/หลังกำแพง) อย่าฝืนปะทะถ้าเลือดต่ำ",
          earlyFlowEn = "Scan pushed lanes, wait for enemy escapes to be used, and gank from blind angles.",
          midFlowTh = "คุมพุ่มไม้ในป่าศัตรูเพื่อดักจับตัวบางที่เดินหลง รีบเปลี่ยนคิลเป็นป้อมหรือ Dragon/Herald ทันที",
          midFlowEn = "Control vision inside enemy jungle to pick isolated squishies and convert straight to objectives.",
          lateFlowTh = "อย่ายืนหน้าไฟต์ อ้อมปีกข้างรอศัตรูใช้ CC หลักหมดก่อน แล้วพุ่งเก็บ ADC/Mage ให้ตายในชุดเดียว",
          lateFlowEn = "Flank instead of frontlining; wait for major CC to be spent before diving the enemy backline.",
        )
      isScalingCarry ->
        JungleChampionGuide(
          archetypeTh = "สายฟาร์มเลทเกม (Scaling Carry)",
          archetypeEn = "Scaling Carry Jungler",
          clearRouteTh = "Safe Full Clear (เน้นฝั่งตรงข้ามตัวป่าศัตรู) → ฟาร์มวนตามรอบเกิดแคมป์",
          clearRouteEn = "Safe Full Clear (path away from invading junglers) → efficient camp cycling",
          campComboTh = "ไคต์มอนสเตอร์ถอยหลังขณะตีปกติ → ใช้ $ab1 + $ab2 ตอนมอนรวมกลุ่ม • เก็บ $ab3 ไว้หนีถ้าโดนบุก",
          campComboEn = "Kite monsters backward between autos → use $ab1 + $ab2 on grouped camps → hold $ab3 against invades.",
          firstItemId = firstItem,
          firstItemReasonTh = "เป็นฐานสำคัญของสเกลดาเมจ ช่วยเร่งจังหวะฟาร์มและเข้าสู่ Power Spike เร็วขึ้น",
          firstItemReasonEn = "Core scaling foundation that accelerates camp speed toward your mid/late spike.",
          earlyFlowTh = "วาง Ward ป้องกันทางเข้าป่า หลีกเลี่ยงการปะทะเสี่ยงช่วง Lv.1–5 โฟกัสแค่เคาน์เตอร์แก๊งค์ที่ชัวร์",
          earlyFlowEn = "Ward jungle entrances, avoid risky Lv.1–5 duels, and prioritize guaranteed counter-ganks.",
          midFlowTh = "ฟาร์มเลนข้าง+แคมป์ต่อให้ครบชิ้นที่ 2–3 ก่อนเทใจเปิดไฟต์ใหญ่ เลือกเก็บ Herald/Dragon ตอนเห็นตัวป่าศัตรูอยู่อีกฝั่ง",
          midFlowEn = "Hit your 2–3 item spike efficiently; trade objectives on the opposite side of the map.",
          lateFlowTh = "คุณคือดาเมจหลักของทีม ยืนหลังแนวหน้า รอไฟต์เปิดแล้วค่อยสาดดาเมจเต็มชุดพร้อมเก็บ Baron/Elder",
          lateFlowEn = "Play behind your frontline as primary DPS; melt objectives and clean up extended teamfights.",
        )
      else ->
        JungleChampionGuide(
          archetypeTh = if (isApClear) "AP Skirmisher / Control" else "Bruiser / Duelist Jungler",
          archetypeEn = if (isApClear) "AP Skirmisher / Control" else "Bruiser / Duelist Jungler",
          clearRouteTh = "Red → Krugs/Raptors → Blue → Scuttle (เช็กโอกาสแก๊งค์เลนกลาง/ข้าง)",
          clearRouteEn = "Red → Krugs/Raptors → Blue → Scuttle (check Mid/side lane gank angles)",
          campComboTh = "ใช้ $ab1 + โจมตีปกติ → $ab2 สลับกันเพื่อรักษาจังหวะสกิล • แทรก $ab3 ตอนมอนเลือดลดครึ่ง",
          campComboEn = "Cycle $ab1 → auto → $ab2 smoothly to keep DPS up; weave $ab3 midway through the camp.",
          firstItemId = firstItem,
          firstItemReasonTh = "เพิ่มทั้งพลังการดวล 2v2 ในแม่น้ำและความเร็วเคลียร์แคมป์อย่างสมดุล",
          firstItemReasonEn = "Balances river 2v2 dueling power with consistent camp clearing speed.",
          earlyFlowTh = "แข่งจังหวะ Scuttle Crab ร่วมกับเลนที่มีสิทธิ์ดัน (Lane Priority) เน้นสู้ไฟต์ย่อย 2v2 ที่ทีมขยับไวกว่า",
          earlyFlowEn = "Contest Scuttle Crab only when nearby lanes have priority; take favorable 2v2 skirmishes.",
          midFlowTh = "จับคู่กับ Mid/Support เดินดันเวฟและแย่งวิสัยทัศน์รอบ Dragon / Rift Herald เพื่อกดดันพื้นที่",
          midFlowEn = "Pair with Mid/Support to shove waves and lock vision control around Dragon and Herald.",
          lateFlowTh = "คุมจังหวะเข้า-ออกในไฟต์ รอศัตรูแยกตำแหน่งเพื่อจับคิล แล้วปิดเกมด้วย Baron หรือ Elder Dragon",
          lateFlowEn = "Weave in and out of teamfights, punish mispositioned enemies, and close out with Baron/Elder.",
        )
    }
  }
}

// ============================================================================
// B4 — Base Stats Estimator (Lv.1 vs Lv.15)
// ============================================================================

data class BaseStatsSnapshot(
  val level: Int,
  val hp: Int,
  val armor: Int,
  val mr: Int,
  val ad: Int,
  val moveSpeed: Int,
  val attackSpeed: String,
)

object BaseStatsEstimator {
  fun estimate(champion: ChampionData, level: Int): BaseStatsSnapshot {
    val isTank = champion.tankinessRating >= 7
    val isRange = champion.primaryRole == ChampionRole.MARKSMAN || champion.primaryRole == ChampionRole.MAGE
    val hp1 = 560 + champion.tankinessRating * 14
    val armor1 = 30 + champion.tankinessRating * 2
    val mr1 = 30 + if (isRange) 0 else 4
    val ad1 = if (champion.damageType == DamageType.AD) 54 + champion.dpsRating else 50
    val ms = if (champion.mobilityRating >= 7) 355 else if (isRange) 340 else 348
    val as1 = if (champion.primaryRole == ChampionRole.MARKSMAN) 0.78 else 0.70

    return if (level <= 1) {
      BaseStatsSnapshot(1, hp1, armor1, mr1, ad1, ms, String.format("%.2f", as1))
    } else {
      val growthFactor = 14
      val hp15 = hp1 + growthFactor * (if (isTank) 128 else if (isRange) 96 else 112)
      val armor15 = armor1 + growthFactor * (if (isTank) 5 else 4)
      val mr15 = mr1 + growthFactor * (if (isRange) 1 else 2)
      val ad15 = ad1 + growthFactor * (if (champion.damageType == DamageType.AD) 4 else 3)
      val as15 = as1 + growthFactor * (if (champion.primaryRole == ChampionRole.MARKSMAN) 0.032 else 0.018)
      BaseStatsSnapshot(15, hp15, armor15, mr15, ad15, ms, String.format("%.2f", as15))
    }
  }
}

// ============================================================================
// C1 — Wild Rift Map & Objective Timers Cheat Sheet
// ============================================================================

data class ObjectiveTimerInfo(
  val nameTh: String,
  val nameEn: String,
  val firstSpawn: String,
  val respawn: String,
  val tipTh: String,
  val tipEn: String,
)

object ObjectiveTimersGuide {
  val TIMERS: List<ObjectiveTimerInfo> =
    listOf(
      ObjectiveTimerInfo(
        nameTh = "ปูแม่น้ำ (Scuttle Crab)",
        nameEn = "Scuttle Crab",
        firstSpawn = "1:25",
        respawn = "1:45",
        tipTh = "คุมวิสัยทัศน์แม่น้ำและเพิ่มความเร็วเดินให้ทีม ชนะได้เปรียบถ้าเลนข้างช่วยดันก่อน",
        tipEn = "Grants river vision and speed shrine; contest when adjacent lanes have priority.",
      ),
      ObjectiveTimerInfo(
        nameTh = "มังกรธาตุ (Elemental Dragon)",
        nameEn = "Elemental Dragon",
        firstSpawn = "5:00",
        respawn = "5:00",
        tipTh = "วางวิสัยทัศน์ก่อนเกิด 30 วินาที สื่อสารให้ AD/Support ดันเวฟรอ",
        tipEn = "Set up vision 30s early and ask Duo lane to shove waves before rotating.",
      ),
      ObjectiveTimerInfo(
        nameTh = "Rift Herald (ด้วงแม่น้ำ)",
        nameEn = "Rift Herald",
        firstSpawn = "5:00",
        respawn = "—",
        tipTh = "เหมาะเรียกเปิดป้อมกลางหรือป้อมที่ยังมีโล่ทองเพื่อเร่งทองเข้ากลางเกม",
        tipEn = "Drop to crack Mid turret plates and unlock global map pressure.",
      ),
      ObjectiveTimerInfo(
        nameTh = "Baron Nashor",
        nameEn = "Baron Nashor",
        firstSpawn = "12:00",
        respawn = "3:30",
        tipTh = "อย่ารีบตีตอนศัตรูครบ 5 คน เก็บวิสัยทัศน์และจับคิลตัวป่า/แครี่ศัตรูก่อน",
        tipEn = "Avoid flipping Baron 5v5; clear wards and secure a pick first.",
      ),
      ObjectiveTimerInfo(
        nameTh = "มังกรผู้เฒ่า (Elder Dragon)",
        nameEn = "Elder Dragon",
        firstSpawn = "18:00",
        respawn = "6:00",
        tipTh = "บัฟ Execute ตัดสินเกม เก็บ Ult และ Smite ให้พร้อมสำหรับไฟต์สุดท้าย",
        tipEn = "Game-ending Execute buff; hold Ults and Smite strictly for this fight.",
      ),
    )
}

// ============================================================================
// C2 — Upcoming Patch Roadmap & Countdown
// ============================================================================

data class PatchRoadmapItem(
  val version: String,
  val dateIso: String,
  val noteTh: String,
  val noteEn: String,
)

object PatchRoadmapSchedule {
  val UPCOMING: List<PatchRoadmapItem> =
    listOf(
      PatchRoadmapItem("8.0", "2027-01-06", "อัปเดตซีซันใหญ่ต้นปี & รีบาลานซ์แผนที่", "Major seasonal update & map adjustments"),
      PatchRoadmapItem("8.1", "2027-04-07", "อัปเดตใหญ่ไตรมาสที่ 2 & แชมป์เปี้ยนใหม่", "Q2 major patch & new champions"),
      PatchRoadmapItem("8.2", "2027-07-07", "อัปเดตกลางปี & ปรับสมดุลไอเทม", "Mid-year patch & item tuning"),
      PatchRoadmapItem("8.3", "2027-09-21", "อัปเดตปลายปี & เตรียม Worlds", "Fall patch & Worlds tuning"),
    )

  fun daysUntil(dateIso: String, today: LocalDate = LocalDate.now()): Long =
    runCatching { ChronoUnit.DAYS.between(today, LocalDate.parse(dateIso)) }.getOrDefault(0L)
}

// ============================================================================
// C4 — Curated Video Guide Links (featuring youtube.com/@lolegacy)
// ============================================================================

data class VideoGuideLink(
  val titleTh: String,
  val titleEn: String,
  val subtitleTh: String,
  val subtitleEn: String,
  val url: String,
)

object VideoGuideLinks {
  const val LOLEGACY_CHANNEL_URL = "https://www.youtube.com/@lolegacy"

  fun linksFor(champion: ChampionData): List<VideoGuideLink> {
    val encodedName = URLEncoder.encode(champion.nameEn, "UTF-8")
    return listOf(
      VideoGuideLink(
        titleTh = "ช่อง LoLegacy (@lolegacy) — คอมโบแชมป์เปี้ยน",
        titleEn = "LoLegacy (@lolegacy) — Champion Combos",
        subtitleTh = "เพลย์ลิสต์รวมคอมโบแชมป์เปี้ยน Wild Rift อ่านง่ายทำตามได้ไว",
        subtitleEn = "Curated Wild Rift champion combo playlists and quick mechanics guides.",
        url = LOLEGACY_CHANNEL_URL,
      ),
      VideoGuideLink(
        titleTh = "ค้นหาคอมโบ ${champion.nameEn} บน LoLegacy",
        titleEn = "Search ${champion.nameEn} combo on LoLegacy",
        subtitleTh = "เปิดคลิปสอนคอมโบและเทคนิคของ ${champion.nameEn} บน YouTube",
        subtitleEn = "Open YouTube search for ${champion.nameEn} combo guide by LoLegacy.",
        url = "https://www.youtube.com/results?search_query=LoLegacy+$encodedName+Wild+Rift+combo",
      ),
      VideoGuideLink(
        titleTh = "ค้นหาเกมเพลย์ High Elo • ${champion.nameEn}",
        titleEn = "High Elo Gameplay • ${champion.nameEn}",
        subtitleTh = "ดูตัวอย่างการยืนเลน เดินเกม และจังหวะไฟต์จากผู้เล่นแรงค์สูง",
        subtitleEn = "Watch high-elo laning, pathing, and teamfight VODs on YouTube.",
        url = "https://www.youtube.com/results?search_query=Wild+Rift+$encodedName+challenger+guide+7.3",
      ),
    )
  }
}

// ============================================================================
// B1 — Meta Trends (Rising / Falling Movers)
// ============================================================================

data class MetaTrendMover(
  val champion: ChampionData,
  val momentumScore: Double,
  val patchTag: PatchChangeType?,
  val reasonTh: String,
  val reasonEn: String,
)

data class MetaTrendsSnapshot(
  val rising: List<MetaTrendMover>,
  val falling: List<MetaTrendMover>,
)

object MetaTrendsBuilder {
  /**
   * Computes a lightweight Rising / Falling momentum snapshot from current WR/PR/BR
   * plus the latest patch notes (buff/nerf signals), requiring zero extra network calls.
   */
  fun build(
    champions: List<ChampionData>,
    patchNotes: List<PatchNoteData>,
    limit: Int = 5,
  ): MetaTrendsSnapshot {
    if (champions.isEmpty()) return MetaTrendsSnapshot(emptyList(), emptyList())

    val latestChanges = patchNotes.firstOrNull { it.isActive }?.changes ?: patchNotes.firstOrNull()?.changes.orEmpty()

    val scored =
      champions.map { champ ->
        val matched =
          latestChanges.firstOrNull { ch ->
            val t = ch.targetName.lowercase()
            t.contains(champ.nameEn.lowercase()) ||
              (champ.nameTh.length >= 2 && t.contains(champ.nameTh.lowercase()))
          }
        val patchBoost =
          when (matched?.changeType) {
            PatchChangeType.BUFF -> 3.0
            PatchChangeType.NEW -> 2.0
            PatchChangeType.NERF -> -3.0
            else -> 0.0
          }
        val score = ((champ.winRatePct - 50.0) * 1.6) + (champ.pickRatePct * 0.08) + (champ.banRatePct * 0.06) + patchBoost
        val reasonTh =
          when (matched?.changeType) {
            PatchChangeType.BUFF -> "เพิ่งได้รับบัฟ • WR ${champ.winRatePct}%"
            PatchChangeType.NERF -> "เพิ่งโดนเนิร์ฟ • WR ${champ.winRatePct}%"
            PatchChangeType.NEW -> "ตัวใหม่/ปรับใหญ่ • WR ${champ.winRatePct}%"
            else ->
              if (score >= 0.0) "WR ${champ.winRatePct}% • Presence ${(champ.pickRatePct + champ.banRatePct).toInt()}%"
              else "WR ${champ.winRatePct}% • แนวโน้มชะลอตัว"
          }
        val reasonEn =
          when (matched?.changeType) {
            PatchChangeType.BUFF -> "Recently buffed • WR ${champ.winRatePct}%"
            PatchChangeType.NERF -> "Recently nerfed • WR ${champ.winRatePct}%"
            PatchChangeType.NEW -> "New / reworked • WR ${champ.winRatePct}%"
            else ->
              if (score >= 0.0) "WR ${champ.winRatePct}% • Presence ${(champ.pickRatePct + champ.banRatePct).toInt()}%"
              else "WR ${champ.winRatePct}% • Cooling off"
          }
        MetaTrendMover(
          champion = champ,
          momentumScore = Math.round(score * 10.0) / 10.0,
          patchTag = matched?.changeType,
          reasonTh = reasonTh,
          reasonEn = reasonEn,
        )
      }

    val rising = scored.sortedByDescending { it.momentumScore }.take(limit)
    val falling = scored.sortedBy { it.momentumScore }.take(limit)
    return MetaTrendsSnapshot(rising = rising, falling = falling)
  }
}
