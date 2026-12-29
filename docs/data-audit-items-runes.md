# Item and rune data audit (Wild Rift 7.3i)

Branch `fix/data-items-runes`. Corrections live in `tools/overrides/items_runes_corrections.json` and are applied by `tools/audit_items_runes.py` (bundled pack, 7.3f seed, test copies) and by `tools/build_standalone_pack.py` (next signed OTA pack, v25).

## Sources

- Riot official Wild Rift patch notes 7.3 and 7.3a-7.3i (https://wildrift.leagueoflegends.com/en-us/news/game-updates/). Riot wins on every number.
- WrTrueMeta item and rune data, used with credit (https://wrtruemeta.com): costs, stats, build paths, passive text.

## sourceType rules

- `OFFICIAL_PATCH_NOTES`: only where Riot notes confirm the whole entry (Dagger; runes Lethal Tempo, Legend: Haste, Demolish).
- `CUSTOM_USER_PACK`: entries rebuilt from WrTrueMeta and cross-checked with Riot.
- `CURATED_META_ESTIMATE`: not verifiable from either source; values kept as they were.

## Still unverified

- `gluttonous_greaves`: adaptive +12 AD / +20 AP not in WrTrueMeta or Riot notes
- `immortal_treads`: adaptive +12 AD / +20 AP not in WrTrueMeta or Riot notes
- `rod_of_ages`: pack shows stacked ranges; WrTrueMeta base 50 AP / 350 HP / 400 Mana, Riot 7.3f +20 HP / +40 Mana per stack, max stacks not confirmed
- `diadem_of_songs`: equivalent (+400(+800) Mana = 1200 Mana)
- `long_sword`: starter not in WrTrueMeta or Riot 7.3-7.3i notes
- `amplifying_tome`: starter not in WrTrueMeta or Riot 7.3-7.3i notes
- `ruby_crystal`: starter not in WrTrueMeta or Riot 7.3-7.3i notes
- `relic_shield`: starter not in WrTrueMeta or Riot 7.3-7.3i notes
- `spectral_sickle`: starter not in WrTrueMeta or Riot 7.3-7.3i notes

## How to re-run

```
python3 tools/audit_items_runes.py --check   # exit 1 when a bundled file drifts
python3 tools/audit_items_runes.py           # re-apply
python3 tools/build_standalone_pack.py --key-file <key>   # signed OTA v25 with the same corrections
```

## Items

### Long Sword (`long_sword`)

Source: Not listed in WrTrueMeta and not in Riot 7.3-7.3i notes; values kept, marked unverified.

| field | old | new |
|---|---|---|
| sourceType | OFFICIAL_PATCH_NOTES | CURATED_META_ESTIMATE |

### Amplifying Tome (`amplifying_tome`)

Source: Not listed in WrTrueMeta and not in Riot 7.3-7.3i notes; values kept, marked unverified.

| field | old | new |
|---|---|---|
| sourceType | OFFICIAL_PATCH_NOTES | CURATED_META_ESTIMATE |

### Ruby Crystal (`ruby_crystal`)

Source: Not listed in WrTrueMeta and not in Riot 7.3-7.3i notes; values kept, marked unverified.

| field | old | new |
|---|---|---|
| sourceType | OFFICIAL_PATCH_NOTES | CURATED_META_ESTIMATE |

### Relic Shield (`relic_shield`)

Source: Not listed in WrTrueMeta and not in Riot 7.3-7.3i notes; values kept, marked unverified.

| field | old | new |
|---|---|---|
| sourceType | OFFICIAL_PATCH_NOTES | CURATED_META_ESTIMATE |

### Spectral Sickle (`spectral_sickle`)

Source: Not listed in WrTrueMeta and not in Riot 7.3-7.3i notes; values kept, marked unverified.

| field | old | new |
|---|---|---|
| sourceType | OFFICIAL_PATCH_NOTES | CURATED_META_ESTIMATE |

### Trinity Force (`trinity_force`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +30 AD, +30% AS, +250 HP, +25 AH | +36 AD, +333 HP, +30% Attack Speed, +15 Ability Haste |
| statsSummaryTh | +30 AD, +30% ความเร็วโจมตี, +250 HP, +25 เร่งสกิล | +36 AD, +333 เลือด, +30% ความเร็วโจมตี, +15 เร่งสกิล |
| passiveNameEn | Spellblade | Spellblade / Valor |
| passiveNameTh | ฟันเสริมพลังหลังใช้สกิล | Spellblade / Valor |
| passiveDescEn | Empowers next basic attack with 200% base AD bonus damage and move speed. | Spellblade: Using an ability causes the next attack used within 10 seconds to deal bonus physical damage equal to 200% base AD (1.5s Cooldown). Damage is reduced vs structures. Valor: Attacks grant 20 Move Speed for 2 seconds. Bonuses do not stack. Ranged champions gain halved values. |
| passiveDescTh | หลังใช้สกิล โจมตีปกติครั้งถัดไปแรงขึ้น 200% Base AD พร้อมวิ่งไว | Spellblade: หลังใช้สกิล การโจมตีปกติครั้งถัดไปภายใน 10 วิ ทำดาเมจกายภาพเพิ่ม 200% ของ AD พื้นฐาน (คูลดาวน์ 1.5 วิ) ดาเมจใส่สิ่งก่อสร้างลดลง Valor: โจมตีปกติแล้วได้ความเร็วเคลื่อนที่ +20 นาน 2 วิ (ไม่ซ้อน) แชมป์ระยะไกลได้ครึ่งเดียว |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Divine Sunderer (`divine_sunderer`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Tank Shred & Heal | Spellblade |
| passiveNameTh | ฟันตาม % เลือดและดูดเลือด | Spellblade |
| passiveDescEn | Spellblade deals max-HP percentage damage and heals you—premier anti-tank fighter core. | After using an ability, your next attack within 10 seconds deals (10% melee / 7% ranged) of target’s maximum health as bonus physical damage. If the target is a champion, heal for (6% melee / 2.5% ranged) of the target's maximum health. (1.5s Cooldown) Damage is reduced vs structure. |
| passiveDescTh | ฟันโดนคิดความเสียหายตาม % เลือดสูงสุดและฮีลตัวเอง แก้ทางแทงค์เลือดเยอะได้ดีมาก | หลังใช้สกิล การโจมตีครั้งถัดไปภายใน 10 วิ ทำดาเมจกายภาพเพิ่ม 10% (ระยะใกล้) / 7% (ระยะไกล) ของเลือดสูงสุดเป้าหมาย ถ้าเป็นแชมเปี้ยนจะฮีล 6% / 2.5% ของเลือดสูงสุดเป้าหมาย (คูลดาวน์ 1.5 วิ) ดาเมจใส่สิ่งก่อสร้างลดลง |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Black Cleaver (`black_cleaver`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +40 AD, +350 HP, +20 AH | +40 AD, +400 HP, +20 Ability Haste |
| statsSummaryTh | +40 AD, +350 HP, +20 เร่งสกิล | +40 AD, +400 เลือด, +20 เร่งสกิล |
| passiveNameEn | Armor Shred | Sunder / Rage |
| passiveNameTh | เจาะเกราะสะสมทั้งทีม | Sunder / Rage |
| passiveDescEn | Physical damage reduces enemy armor up to 24%, helping all AD teammates. | Sunder: Dealing physical damage to a champion reduces their Armor by 6% for 6 seconds, stacking 5 times for 30% reduction. Rage: Gain 20 Movement Speed when you deal physical damage. When moving toward enemy champions with 5 Sunder stacks, gain 40 Move Speed. Ranged champions gain halved values. |
| passiveDescTh | ตีโดนศัตรูซ้อนทับลดเกราะสูงสุด 24% ช่วยให้เพื่อนสาย AD ตีแทงค์เข้า | Sunder: ทำดาเมจกายภาพใส่แชมเปี้ยนจะลดเกราะเป้าหมาย 6% นาน 6 วิ ซ้อนได้ 5 ครั้ง (ลดสูงสุด 30%) Rage: ทำดาเมจกายภาพแล้วได้ความเร็วเคลื่อนที่ +20 ถ้าวิ่งเข้าหาแชมเปี้ยนที่ติด Sunder ครบ 5 สแตคจะได้ +40 แชมป์ระยะไกลได้ครึ่งเดียว |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Blade of the Ruined King (`botrk`)

Source: WrTrueMeta (https://wrtruemeta.com); WrTrueMeta text; 7% ranged / 9% melee per Riot 7.3a + 7.3h

| field | old | new |
|---|---|---|
| statsSummaryEn | +20 AD, +35% AS, +10% Vamp | +40 AD, +30% Attack Speed, +12% Lifesteal |
| statsSummaryTh | +20 AD, +35% ความเร็วโจมตี, +10% ดูดเลือด | +40 AD, +30% ความเร็วโจมตี, +12% ดูดเลือด |
| passiveNameEn | Ruined Strikes | Ruined Strike / Drain |
| passiveNameTh | ตีตาม % เลือดปัจจุบัน + สโลว์ | Ruined Strike / Drain |
| passiveDescEn | On-hit current HP% damage and 3-hit slow siphon against high-HP targets. | Ruined Strike: Attacks deal bonus physical damage on hit equal to 7% of the target's current Health (9% for melee), minimum 15 and at most 100 against monsters. Drain: Hitting the same enemy champion 3 times with attacks or abilities slows them by 30% for 1.5 seconds. (30s Cooldown) |
| passiveDescTh | ตีติดโบนัส % เลือดปัจจุบันพร้อมดูดความเร็วเคลื่อนที่ เหมาะเจอแทงค์และไฟต์ 1v1 | Ruined Strike: การโจมตีทำดาเมจกายภาพเพิ่มเท่ากับ 7% (ระยะใกล้ 9%) ของเลือดปัจจุบันเป้าหมาย ขั้นต่ำ 15 และสูงสุด 100 ต่อมอนสเตอร์ Drain: โจมตีหรือใช้สกิลโดนแชมเปี้ยนตัวเดิม 3 ครั้ง จะสโลว์เป้าหมาย 30% นาน 1.5 วิ (คูลดาวน์ 30 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Eclipse (`eclipse`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +55 AD, +20 AH | +60 AD, +20 Ability Haste |
| statsSummaryTh | +55 AD, +20 เร่งสกิล | +60 AD, +20 เร่งสกิล |
| passiveNameTh | คอมโบ 2 ฮิตได้โล่และ % เลือด | Ever Rising Moon |
| passiveDescEn | 2 quick hits deal bonus max-HP% damage and grant a short shield for trades. | Hitting an enemy champion with 2 separate attacks or abilities within 1.8s deals bonus physical damage equal to 7% of the target's max Health (3.5% for ranged champions), and grants you a shield that absorbs damage equal to 150 + 40% bonus Attack Damage (70 + 18% bonus Attack Damage for ranged champions) for 2s. (6s Cooldawn) |
| passiveDescTh | โจมตีหรือสกิลครบ 2 ครั้งใน 1.8 วิ สร้างความเสียหาย % เลือดและได้เกราะชั่วคราว | โจมตีหรือใช้สกิลโดนแชมเปี้ยน 2 ครั้งภายใน 1.8 วิ ทำดาเมจกายภาพเพิ่ม 7% ของเลือดสูงสุดเป้าหมาย (ระยะไกล 3.5%) และได้โล่ 150 + 40% bonus AD (ระยะไกล 70 + 18% bonus AD) นาน 2 วิ (คูลดาวน์ 6 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Infinity Edge (`infinity_edge`)

Source: WrTrueMeta (https://wrtruemeta.com); Riot 7.3 build path B.F. Sword 1500 + Pickaxe 800 + Brawler's Gloves 500 + 700 = 3500 (WrTrueMeta header shows 3400)

| field | old | new |
|---|---|---|
| statsSummaryEn | +55 AD, +25% Crit Rate | +75 AD, +25% Crit |
| statsSummaryTh | +55 AD, +25% อัตราคริ | +75 AD, +25% อัตราคริ |
| passiveNameEn | Infinity Crit Multiplier | Infinity |
| passiveNameTh | คูณความแรงคริติคอล | Infinity |
| passiveDescEn | Significantly boosts critical strike damage for marksmen and Yasuo. | Critical Strikes deal 230% damage instead of 200%. |
| passiveDescTh | เพิ่มความแรงคริติคอลมหาศาล หัวใจของแครี่สายคริและ Yasuo | ดาเมจคริติคอลเพิ่มจาก 200% เป็น 230% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Bloodthirster (`bloodthirster`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Bloodsworn / Ichorshield | Ichorshield |
| passiveNameTh | โล่เลือดล้นและสเกลดูดเลือด | Ichorshield |
| passiveDescEn | Overhealing converts excess lifesteal into a protective shield; grants bonus AD and sustain in extended duels. | Overhealing from your Lifesteal becomes a shield, up to 165-345 (based on level). |
| passiveDescTh | การดูดเลือดส่วนเกินเปลี่ยนเป็นโล่ป้องกัน พร้อมเสริมพลังโจมตีกายภาพสูงสำหรับแครี่และไฟต์เตอร์ | ฮีลส่วนเกินจากดูดเลือด (Lifesteal) จะกลายเป็นโล่ สูงสุด 165-345 (ตามเลเวล) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Phantom Dancer (`phantom_dancer`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +25 AD, +35% AS, +25% Crit | +40% Attack Speed, +25% Crit |
| statsSummaryTh | +25 AD, +35% AS, +25% คริ | +40% ความเร็วโจมตี, +25% อัตราคริ |
| passiveNameTh | ตีไวขึ้นและวิ่งคล่อง | Spectral Waltz |
| passiveDescEn | Grants attack speed and movement speed on attacks for smooth kiting. | Landing an attack on a champion grants 6% Attack Speed and 1% Movement Speed for 6 seconds, stacking up to 5 times. |
| passiveDescTh | เพิ่มความเร็วโจมตีและวิ่งไคท์หนีแทงค์หรือไฟต์เตอร์ที่พุ่งเข้าใส่ | โจมตีโดนแชมเปี้ยนได้ความเร็วโจมตี 6% และความเร็วเคลื่อนที่ 1% นาน 6 วิ ซ้อนได้ 5 ครั้ง |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Youmuu's Ghostblade (`youmuus_ghostblade`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +55 AD, +15 AH, +15 Armor Pen | +55 AD, +15 Ability Haste, +4% Move Speed, +15 Armor Pen |
| statsSummaryTh | +55 AD, +15 เร่งสกิล, +15 เจาะเกราะ | +55 AD, +15 เร่งสกิล, +4% ความเร็วเคลื่อนที่, +15 เจาะเกราะ |
| passiveNameEn | Momentum Roam | Momentum |
| passiveNameTh | วิ่งโรมไว + ตีแรกเร็ว | Momentum |
| passiveDescEn | Out-of-combat movement speed and burst attack speed for roaming assassins. | 3 seconds after combat with enemy champions ends, gain 30 bonus Movement Speed (20 for ranged champions). |
| passiveDescTh | เร่งความเร็วเคลื่อนที่นอกการต่อสู้ ช่วยเดินเกมแก๊งและล้วงตัวบาง | หลังออกจากการต่อสู้กับแชมเปี้ยน 3 วิ ได้ความเร็วเคลื่อนที่ +30 (ระยะไกล +20) |
| counterTags | ['ENGAGE_MOBILITY'] | ['ENGAGE_MOBILITY', 'ARMOR_PEN'] |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Essence Reaver (`essence_reaver`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +40 AD, +25% Crit, +20 AH | +55 AD, +25% Crit, +20 Ability Haste |
| statsSummaryTh | +40 AD, +25% คริ, +20 เร่งสกิล | +55 AD, +25% อัตราคริ, +20 เร่งสกิล |
| passiveNameEn | Essence Flare | Spellblade |
| passiveNameTh | สกิลติดคริแรงขึ้น + รีมานา | Spellblade |
| passiveDescEn | Empowers active abilities with critical scaling and restores mana on hit. | After casting an ability, your next attack within 10 seconds deals bonus physical damage equal to 135% base + 0-80 (based on Critical Rate) and restores Mana equal to 50% of the damage dealt. (1.5s Cooldown) |
| passiveDescTh | สกิลโจมตีแรงขึ้นตามอัตราคริและฟื้นฟูมานาเมื่อตีปกติ เหมาะกับ Smolder/Lucian | หลังใช้สกิล การโจมตีครั้งถัดไปภายใน 10 วิ ทำดาเมจกายภาพเพิ่ม 135% ของ AD พื้นฐาน + 0-80 (ตามโอกาสคริ) และคืนมานา 50% ของดาเมจที่ทำ (คูลดาวน์ 1.5 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Navori Quickblades (`navori_quickblades`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +45 AD, +25% Crit, +15 AH | +40% Attack Speed, +25% Crit, +4% Move Speed |
| statsSummaryTh | +45 AD, +25% คริ, +15 เร่งสกิล | +40% ความเร็วโจมตี, +25% อัตราคริ, +4% ความเร็วเคลื่อนที่ |
| passiveNameEn | Transcendence Cooldown | Deft Strikes |
| passiveNameTh | ตีติดคริลดคูลดาวน์สกิล | Deft Strikes |
| passiveDescEn | Critical attacks reduce remaining non-ultimate ability cooldowns. | Attacks reduce the remaining cooldowns of your basic abilities by 15%. |
| passiveDescTh | โจมตีติดคริช่วยลดคูลดาวน์สกิล 1-3 ทันที เล่นคอมโบต่อเนื่อง | การโจมตีลดคูลดาวน์ที่เหลือของสกิลพื้นฐานลง 15% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Sterak's Gage (`steraks_gage`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +400 HP, +50% Base AD | +400 HP, +20% Tenacity |
| statsSummaryTh | +400 พลังชีวิต, +50% Base AD | +400 เลือด, +20% Tenacity |
| passiveNameEn | Lifeline Shield + Tenacity | Lifeline / Sterak's Fury |
| passiveNameTh | โล่กันเบิร์ส + Tenacity | Lifeline / Sterak's Fury |
| passiveDescEn | Grants a massive lifeline shield and Tenacity when dropping below 35% HP. | Lifeline: Damage that puts you under 35% Health grants a shield equal to 75% of your bonus Health that decays over 5 seconds. (70s Cooldown) Sterak's Fury: Triggering Lifeline increases size, empowers you and removes all crowd control effects on you (except Airborne) for 8 seconds. |
| passiveDescTh | กางโล่ขนาดใหญ่และเพิ่มต้าน CC เมื่อเลือดต่ำกว่า 35% เหมาะกับไฟต์เตอร์ชนแนวหน้า | Lifeline: เมื่อโดนดาเมจจนเลือดต่ำกว่า 35% ได้โล่เท่ากับ 75% ของเลือดโบนัส ค่อย ๆ ลดลงใน 5 วิ (คูลดาวน์ 70 วิ) Sterak's Fury: เมื่อ Lifeline ทำงาน ตัวใหญ่ขึ้น เสริมพลัง และล้าง CC ทั้งหมด (ยกเว้นลอยกลางอากาศ) นาน 8 วิ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Luden's Echo (`ludens_echo`)

Source: WrTrueMeta (https://wrtruemeta.com); Riot Wild Rift patch notes 7.3 (Echo text: primary target + up to 5 nearby enemies) and 7.3f (80 + 9% AP / 22.5 + 1.4% AP)

| field | old | new |
|---|---|---|
| statsSummaryEn | +85 AP, +300 Mana, +20 AH | +100 AP, +10 Ability Haste, +500 Mana |
| statsSummaryTh | +85 AP, +300 มานา, +20 เร่งสกิล | +100 AP, +10 เร่งสกิล, +500 มานา |
| passiveNameEn | Echo Splash | Echo |
| passiveNameTh | ระเบิดเวทเสริมต้นเกม | Echo |
| passiveDescEn | Adds magic burst splash on ability hits for wave clear and poke. | Your next damaging ability or empowered basic attack deals 80 + 9% Ability Power magic damage to the primary target and up to 5 nearby enemies. For each fewer target hit, the primary target takes an additional 22.5 + 1.4% Ability Power magic damage. (9s Cooldown) |
| passiveDescTh | เพิ่มโบนัสเบิร์สเวทเมื่อชาร์จเต็ม ช่วยเคลียร์เวฟไวและตอดแรง | สกิลที่ทำดาเมจหรือการโจมตีเสริมพลังครั้งถัดไป ทำดาเมจเวท 80 + 9% AP ใส่เป้าหมายหลักและศัตรูใกล้เคียงสูงสุด 5 ตัว ทุกเป้าที่น้อยลง 1 ตัว เป้าหมายหลักโดนเพิ่ม 22.5 + 1.4% AP (คูลดาวน์ 9 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Rabadon's Deathcap (`rabadons_deathcap`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +100 AP | +130 AP |
| statsSummaryTh | +100 พลังเวท (AP) | +130 AP |
| passiveNameEn | Overkill Amplification | Overkill |
| passiveNameTh | คูณ AP ทั้งตัว 20-45% | Overkill |
| passiveDescEn | Scales total Ability Power dramatically into mid and late game. | Increases Ability Power by 30%. |
| passiveDescTh | เพิ่มพลังเวททั้งหมดเป็นเปอร์เซ็นต์ ทำดาเมจเวททะลุทะลวงช่วงกลาง-ท้ายเกม | เพิ่มพลังเวท (AP) 30% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Infinity Orb (`infinity_orb`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameTh | สกิลติดคริใส่ศัตรูเลือดต่ำ | Inevitable Demise |
| passiveDescEn | Abilities critically strike enemies under 35% HP for crisp burst finishes. | Abilities and empowered attacks Critically Strike for 20% bonus damage against enemies below 40% Health. |
| passiveDescTh | สกิลติดคริแรงขึ้น 20% เมื่อศัตรูเลือดต่ำกว่า 35% ปิดคอมโบสังหารแน่นอน | สกิลและการโจมตีเสริมพลังคริติคอลทำดาเมจเพิ่ม 20% ใส่ศัตรูที่เลือดต่ำกว่า 40% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Lich Bane (`lich_bane`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Arcane Spellblade | Spellblade |
| passiveNameTh | ตีปกติติดโบนัสเวท | Spellblade |
| passiveDescEn | Empowers basic attack after spells—core for AP assassins & Sylas/Ekko. | Using an ability causes the next attack used within 10 seconds to deal bonus magic damage equal to 75% base AD + 50% AP. (1.5s Cooldown) Damage is reduced vs structures. |
| passiveDescTh | หลังใช้สกิล โจมตีปกติจะติดดาเมจเวทแรง เหมาะกับสายแอสซาซิน/บรูเซอร์เวท | หลังใช้สกิล การโจมตีครั้งถัดไปภายใน 10 วิ ทำดาเมจเวทเพิ่ม 75% ของ AD พื้นฐาน + 50% AP (คูลดาวน์ 1.5 วิ) ดาเมจใส่สิ่งก่อสร้างลดลง |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Riftmaker (`riftmaker`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | True Damage Ramp | Void Corruption / Void Infusion |
| passiveNameTh | ซ้อนทับแปลงเป็น True Damage | Void Corruption / Void Infusion |
| passiveDescEn | Ramps bonus damage into True Damage during prolonged fights—melts tanky comps. | Void Corruption: Every 1 seconds in combat with enemy champions, deal 2% bonus damage, up to 8%. At maximum strength, gain Omni Vamp. (10% for melee champions / 6% for ranged champions). Void Infusion: Gain 2% of your bonus Health as Ability Power. |
| passiveDescTh | ยิ่งสู้ต่อเนื่องยิ่งแรงและแปลงเป็น True Damage ละลายแทงค์ในไฟต์ยาว | Void Corruption: ทุก 1 วิที่ต่อสู้กับแชมเปี้ยน ทำดาเมจเพิ่ม 2% สูงสุด 8% เมื่อเต็มได้ Omnivamp 10% (ระยะใกล้) / 6% (ระยะไกล) Void Infusion: ได้ AP เท่ากับ 2% ของเลือดโบนัส |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Nashor's Tooth (`nashors_tooth`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +45% AS, +20 AH, Adaptive AP/AD | +80 AP, +50% Attack Speed, +15 Ability Haste |
| statsSummaryTh | +45% ความเร็วโจมตี, +20 เร่งสกิล, Adaptive AP/AD | +80 AP, +50% ความเร็วโจมตี, +15 เร่งสกิล |
| passiveNameEn | On-Hit Arcane | Gnaw |
| passiveNameTh | ตีไวติดโบนัสเวท | Gnaw |
| passiveDescEn | Sustained attack speed and magic on-hit damage for hybrid carries like Kai'Sa. | Attacks deal 15 + 20% bonus Ability Power magic damage on hit. |
| passiveDescTh | เพิ่มความเร็วโจมตีและดาเมจเวทบนการโจมตี เหมาะกับ Kai'Sa และไฟต์เตอร์เวท | การโจมตีทำดาเมจเวทเพิ่ม 15 + 20% bonus AP |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Rod of Ages (`rod_of_ages`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Veteran Scaling | Eternity / Veteran |
| passiveNameTh | สะสมพลังเลือด-มานา-AP ตามเวลา | Eternity / Veteran |
| passiveDescEn | Gains bonus HP, Mana, and AP every 45 seconds—core for Swain and battlemages. | Eternity: Restore Mana equal to 20% of the damage taken from champions. Regen Health equal to 20% Mana spent. Capped at 25 Health per cast. Veteran: Each stack provides 20 Health, 40 Mana and 4 Ability Power, stacking at a rate of 1 every 35 seconds. Max of 10 stacks, providing 200 Health, 400 Mana, and 40 Ability Power. |
| passiveDescTh | เพิ่มเลือด มานา และพลังเวทสะสมตามเวลา เหมาะกับ Swain และเมจสายชนแนวหน้า | Eternity: คืนมานา 20% ของดาเมจที่ได้รับจากแชมเปี้ยน และฟื้นเลือด 20% ของมานาที่ใช้ (สูงสุด 25 ต่อครั้ง) Veteran: ทุก 35 วิ ได้สแตคละ +20 เลือด +40 มานา +4 AP สูงสุด 10 สแตค (+200 เลือด +400 มานา +40 AP) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Rylai's Crystal Scepter (`rylais_scepter`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +70 AP, +350 HP | +65 AP, +350 HP |
| statsSummaryTh | +70 AP, +350 พลังชีวิต | +65 AP, +350 เลือด |
| passiveNameEn | Rimefrost Slow | Icy |
| passiveNameTh | สกิลเวทติดสโลว์ 30% | Icy |
| passiveDescEn | Damaging abilities slow enemies by 30%—pairs smoothly with Brand and Swain AoE. | Damaging abilities and empowered attacks slow enemies by 30% for 0.75 second. |
| passiveDescTh | สกิลเวททุกชนิดทำให้ศัตรูช้าลง 30% เข้ากับ Brand และ Swain ได้ดีมาก | สกิลที่ทำดาเมจและการโจมตีเสริมพลังสโลว์ศัตรู 30% นาน 0.75 วิ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Heartsteel (`heartsteel`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameTh | ทุบสะสมเลือดสูงสุดถาวร | Colossal Consumption |
| passiveDescEn | Stacks permanent max Health in melee skirmishes—huge late-game scaling. | While within 700 units of an enemy champion, charges for 2.5 seconds before dealing a huge strike against the enemy champion. This charged attack deals bonus physical damage equal to 140 + 3.5% of maximum Health, and grants maximum Health equal to 15% of the damage dealt. The charge for each target has a 20 second cooldown. |
| passiveDescTh | ชาร์จตีศัตรูเพื่อเพิ่มพลังชีวิตสูงสุดถาวร ยิ่งเกมยาวยิ่งถึก | อยู่ในระยะ 700 หน่วยจากแชมเปี้ยนศัตรู 2.5 วิ จะชาร์จการโจมตีใหญ่ ทำดาเมจกายภาพเพิ่ม 140 + 3.5% เลือดสูงสุด และได้เลือดสูงสุดถาวร 15% ของดาเมจนั้น (คูลดาวน์ 20 วิ ต่อเป้าหมาย) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Warmog's Armor (`warmogs_armor`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Warmog's Heart | Warmog's Heart / Blessed |
| passiveNameTh | ฟื้นเลือดมหาศาลนอกการต่อสู้ | Warmog's Heart / Blessed |
| passiveDescEn | Regenerates rapid HP out of combat at 1250+ bonus HP and increases incoming healing/shielding by 30%. | Warmog's Heart: If you have at least 1250 bonus Health, restore 3.5% Health per second if you haven't taken damage within the last 5 seconds. Blessed: Increases all healing and shielding effects on you by 30%. |
| passiveDescTh | ฟื้นฟูเลือดรวดเร็วเมื่ออยู่นอกการต่อสู้ (เมื่อมีโบนัสเลือด 1250+) และรับฮีล/โล่แรงขึ้น 30% | Warmog's Heart: ถ้ามีเลือดโบนัสอย่างน้อย 1250 และไม่โดนดาเมจ 5 วิ ฟื้นเลือด 3.5% ต่อวินาที Blessed: ฮีลและโล่ที่ได้รับแรงขึ้น 30% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Sunfire Aegis (`sunfire_aegis`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Immolate Burn | Immolate |
| passiveNameTh | เผาไหม้รอบตัวช่วยเคลียร์เวฟ | Immolate |
| passiveDescEn | Continuous AoE magic burn for jungle clears, wave push, and tank DPS. | On entering combat, deal 20 + 1.5% bonus Health magic damage to nearby enemies every second. Immolate deals 175-250% damage to minions and 130% to monsters. |
| passiveDescTh | เผาไหม้รอบตัวต่อเนื่อง ช่วยเคลียร์ป่า/เลนไว และกดดันแนวหน้า | เมื่อเข้าต่อสู้ ทำดาเมจเวท 20 + 1.5% เลือดโบนัส ใส่ศัตรูรอบตัวทุกวินาที แรงขึ้น 175-250% ต่อมินเนี่ยน และ 130% ต่อมอนสเตอร์ |
| counterTags | [] | ['ANTI_AD_ARMOR'] |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Amaranth's Twinguard (`amaranths_twinguard`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +55 Armor, +55 MR | +300 HP, +50 Armor, +50 Magic Resist |
| statsSummaryTh | +55 เกราะ, +55 ต้านเวท | +300 เลือด, +50 เกราะ, +50 ต้านเวท |
| passiveNameEn | Endurance + Tenacity | Endurance |
| passiveNameTh | สแต็กต้านทาน +30% & Tenacity | Endurance |
| passiveDescEn | Stacks massive dual resistances and 20% Tenacity in extended teamfights. | Gain 1 Endurance stack each second while in combat with enemy champions, up to 5. At max stacks, gain 20% size, 20% Tenacity, 30% bonus Armor and 30% bonus Magic Resist until you leave combat. |
| passiveDescTh | สะสม 5 วินาทีเพิ่มเกราะ/ต้านเวท +30% และลดเวลาติด CC เหมาะเจอศัตรูดาเมจผสม | ขณะต่อสู้กับแชมเปี้ยน ได้ 1 สแตคต่อวินาที สูงสุด 5 เมื่อเต็มตัวใหญ่ขึ้น 20% ได้ Tenacity 20% และเกราะ/ต้านเวทโบนัส +30% จนออกจากการต่อสู้ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Harmonic Echo (`harmonic_echo`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +65 AP, +20 AH, +200 Mana, +6% Heal/Shield Power | +25 AP, +200 HP, +20 Ability Haste, +50% Mana Regen |
| statsSummaryTh | +65 AP, +20 เร่งสกิล, +200 มานา, +6% พลังฮีลและโล่ | +25 AP, +200 เลือด, +20 เร่งสกิล, +50% ฟื้นฟูมานา |
| passiveNameEn | Team Heal Echo | Harmonic Echo |
| passiveNameTh | ฮีลหมู่เมื่อใช้สกิลบัฟเพื่อน | Harmonic Echo |
| passiveDescEn | Restores AoE health to nearby allies when casting healing/shielding spells. | Healing or shielding an allied champion links the effect to the nearest allied champion with the lowest percentage Health, excluding yourself, granting them 30% of that heal or 35% of that shield. With no other ally in range, the original target receives it instead. |
| passiveDescTh | ฮีลเพื่อนรอบข้างอัตโนมัติเมื่อกดฮีลหรือกางโล่ให้เพื่อน | เมื่อฮีลหรือให้โล่เพื่อน เอฟเฟกต์จะส่งต่อไปยังเพื่อนที่ใกล้ที่สุดซึ่งเลือดต่ำสุด (ไม่รวมตัวเอง) 30% ของฮีลหรือ 35% ของโล่ ถ้าไม่มีเพื่อนในระยะ เป้าหมายแรกได้ส่วนนั้นแทน |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Ardent Censer (`ardent_censer`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +65 AP, +250 HP, +10 AH | +50 AP, +4% Move Speed, +50% Mana Regen, +8% Heal/Shield Power |
| statsSummaryTh | +65 AP, +250 HP, +10 เร่งสกิล | +50 AP, +4% ความเร็วเคลื่อนที่, +50% ฟื้นฟูมานา, +8% พลังฮีลและโล่ |
| passiveNameEn | Attack Speed Buff | Censer |
| passiveNameTh | บัฟความเร็วโจมตีให้แครี่ | Censer |
| passiveDescEn | Grants your healed/shielded ally bonus Attack Speed and on-hit magic damage. | Healing or shielding an allied champion other than yourself empowers you both for 6 seconds, granting 25% bonus Attack Speed and 25 bonus magic damage on attacks. |
| passiveDescTh | มอบความเร็วโจมตีและโบนัสดาเมจให้แครี่ทุกครั้งที่ฮีลหรือใส่โล่ | ฮีลหรือให้โล่เพื่อน (ไม่รวมตัวเอง) จะเสริมพลังทั้งคู่ 6 วิ ได้ความเร็วโจมตี +25% และดาเมจเวท +25 ต่อการโจมตี |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Plated Steelcaps (`plated_steelcaps`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Block (10% Basic Attack Reduction) | Block |
| passiveNameTh | Block: ลดดาเมจตีปกติจากแชมเปี้ยน 10% | Block |
| passiveDescEn | Basic attacks from enemy champions deal 10% reduced damage to you. Upgrades at 10:00+ to Armored Advance (+1000g). | Basic attacks from champions deal 10% reduced damage to you. Upgrades at 10:00+ to Armored Advance (+1000g). |
| passiveDescTh | ลดดาเมจการโจมตีปกติจากแชมเปี้ยนศัตรูลง 10% (อัปเกรดขั้น 3 เป็น Armored Advance ได้ตั้งแต่นาที 10:00+ ด้วย 1000g) | ลดดาเมจจากการโจมตีปกติของแชมเปี้ยน 10% (อัปเกรดขั้น 3 เป็น Armored Advance ได้ตั้งแต่นาที 10:00+ ด้วย 1000g) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Mercury's Treads (`mercurys_treads`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Berserker's Greaves (`berserkers_greaves`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Blessed Blade (+5 HP On-Hit) | Blessed Blade |
| passiveNameTh | Blessed Blade: ตีปกติฟื้นเลือด +5 HP | Blessed Blade |
| passiveDescEn | Basic attacks restore 5 Health on hit for early lane sustain alongside +30% Attack Speed. Upgrades at 10:00+ to Gunmetal Greaves (+1000g). | Attacks restore 5 Health on hit. Upgrades at 10:00+ to Gunmetal Greaves (+1000g). |
| passiveDescTh | การโจมตีปกติฟื้นฟูเลือด +5 หน่วยต่อฮิต พร้อม +30% ความเร็วโจมตี (อัปเกรดขั้น 3 เป็น Gunmetal Greaves นาที 10:00+ ด้วย 1000g) | การโจมตีฟื้นเลือด 5 ต่อครั้ง (อัปเกรดขั้น 3 เป็น Gunmetal Greaves นาที 10:00+ ด้วย 1000g) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Boots of Mana (`boots_of_mana`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Magic Break & Big Bully | Equilibrium / Big Bully |
| passiveNameTh | Magic Break (+8 เจาะเวท) + Big Bully (+18 ใส่มินเนี่ยน) | Equilibrium / Big Bully |
| passiveDescEn | Magic Break (+8 Magic Pen), Big Bully (attacks/abilities deal +18 bonus physical damage to minions), and Equilibrium (+50% Base HP Regen without Mana). Upgrades at 10:00+ to Spellslinger's Shoes (+1000g). | Equilibrium: Champions without Mana gain 50% bonus health Regen. Big Bully: Attacks and active abilities deal 18 bonus true damage to minions. Upgrades at 10:00+ to Spellslinger's Shoes (+1000g). |
| passiveDescTh | เจาะต้านเวท +8, ตีปกติและสกิลสร้างดาเมจกายภาพเพิ่ม +18 ใส่มินเนี่ยน (Big Bully) และตัวไม่มีมานาได้รีเลือด +50% (อัปเกรดเป็น Spellslinger's Shoes นาที 10:00+ ด้วย 1000g) | Equilibrium: แชมเปี้ยนที่ไม่ใช้มานาได้ฟื้นฟูเลือดโบนัส 50% Big Bully: การโจมตีและสกิลกดใช้ทำดาเมจจริงเพิ่ม 18 ใส่มินเนี่ยน (อัปเกรดเป็น Spellslinger's Shoes นาที 10:00+ ด้วย 1000g) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Boots of Dynamism (`boots_of_dynamism`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Ionian Boots of Lucidity (`ionian_boots`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Summoned (-15% Spell CD) | Summoned |
| passiveNameTh | Summoned: ลดคูลดาวน์ Spell 15% | Summoned |
| passiveDescEn | Grants +15 Ability Haste, +50% Mana Regen, and reduces Summoner Spell cooldowns by 15%. Upgrades at 10:00+ to Crimson Lucidity (+1000g). | Gain 15% Summoner Spell Haste. Upgrades at 10:00+ to Crimson Lucidity (+1000g). |
| passiveDescTh | เพิ่มเร่งสกิล +15, ฟื้นมานา +50% และลดคูลดาวน์ Summoner Spell 15% (อัปเกรดขั้น 3 เป็น Crimson Lucidity นาที 10:00+ ด้วย 1000g) | ได้ Summoner Spell Haste 15% (อัปเกรดขั้น 3 เป็น Crimson Lucidity นาที 10:00+ ด้วย 1000g) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Zhonya's Hourglass (Stasis) (`stasis_enchant`)

Source: WrTrueMeta (https://wrtruemeta.com); official in-game name (Riot notes / WrTrueMeta)

| field | old | new |
|---|---|---|
| nameEn | Zhonya's Hourglass (Stasis) | Zhonya's Hourglass |
| nameTh | Zhonya's Hourglass (กดอมตะ Stasis) | Zhonya's Hourglass |
| passiveNameEn | Active: Stasis | Stasis (Active) |
| passiveNameTh | กดใช้: Stasis อมตะ 2.5 วินาที | Stasis (Active) |
| passiveDescEn | Active (120s CD): Become invulnerable and untargetable for 2.5s to dodge assassin bursts and fatal ultimates. | Become invulnerable and untargetable for 2.5 seconds, but unable to move, attack, cast abilities or use items. (90s Cooldown) |
| passiveDescTh | กดใช้ (CD 120 วิ): กลายเป็นทองคำอมตะและไม่ตกเป็นเป้า 2.5 วินาที หลบชุดเบิร์สและอัลติล็อกเป้า | กดใช้: เป็นอมตะและเลือกเป้าไม่ได้ 2.5 วิ แต่ขยับ โจมตี ใช้สกิล หรือใช้ไอเทมไม่ได้ (คูลดาวน์ 90 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Quicksilver Sash (Cleanse) (`quicksilver_enchant`)

Source: WrTrueMeta (https://wrtruemeta.com); official in-game name (Riot notes / WrTrueMeta)

| field | old | new |
|---|---|---|
| nameEn | Quicksilver Sash (Cleanse) | Quicksilver Sash |
| nameTh | Quicksilver Sash (กดล้าง CC) | Quicksilver Sash |
| passiveNameEn | Active: Quicksilver | Quicksilver (Active) / Perseverance (Passive) |
| passiveNameTh | กดใช้: ล้าง CC ทันที + กัน CC ชั่วครู่ | Quicksilver (Active) / Perseverance (Passive) |
| passiveDescEn | Active (60s CD): Immediately cleanses all Crowd Control, grants 0.25s CC immunity and +30% Tenacity for 1.5s. | Quicksilver (Active): Removes all crowd control effects currently affecting you, and become immune to crowd control effects for 0.25 seconds. Perseverance (Passive): When the Quicksilver effects ends, grant 30% Tenacity and 30% Slow Resist for 1.5 seconds. (60s Cooldown) Cannot be used during knock up or knock back effects. |
| passiveDescTh | กดใช้ (CD 60 วิ): ล้างสถานะควบคุมทั้งหมดทันที พร้อมกัน CC 0.25 วิ และเพิ่ม Tenacity 30% นาน 1.5 วิ | Quicksilver (Active): กดใช้: ล้าง CC ทั้งหมดที่ติดอยู่ และกัน CC 0.25 วิ Perseverance (Passive): เมื่อ Quicksilver หมดผล ได้ Tenacity 30% และต้านสโลว์ 30% นาน 1.5 วิ (คูลดาวน์ 60 วิ) ใช้ไม่ได้ระหว่างโดนกระแทกลอย/ผลักกระเด็น |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Gargoyle Stoneplate (`gargoyle_enchant`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Active: Unbreakable Shield | Stoneplate (Active) |
| passiveNameTh | กดใช้: โล่ป้องกันขนาดใหญ่ | Stoneplate (Active) |
| passiveDescEn | Active (60s CD): Gain a decaying shield for 4s equal to 100 + 90% bonus HP (+15% when facing 3+ enemies). | Gain a base shield that absorbs damage equal to 100 plus 90% bonus Health and gain size, decayng over 2.5s. (60s Cooldown) |
| passiveDescTh | กดใช้ (CD 60 วิ): สร้างโล่ป้องกันนาน 4 วิ (100 + 90% โบนัสเลือด แรงขึ้นเมื่อใกล้ศัตรูหลายคน) | กดใช้: ได้โล่ 100 + 90% เลือดโบนัส และตัวใหญ่ขึ้น โล่ค่อย ๆ ลดลงใน 2.5 วิ (คูลดาวน์ 60 วิ) |
| counterTags | ['BURST_SHIELD'] | ['BURST_SHIELD', 'ANTI_AD_ARMOR', 'ANTI_AP_BURST'] |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Shurelya's Battlesong (`glory_enchant`)

Source: WrTrueMeta (https://wrtruemeta.com); Riot 7.3 build path total 2450 (WrTrueMeta header shows 2500)

| field | old | new |
|---|---|---|
| statsSummaryEn | +55 AP, +20 AH, +50% Mana Regen, +5% MS • Active Slot | +55 AP, +20 Ability Haste, +4% Move Speed, +50% Mana Regen • Active Slot |
| statsSummaryTh | +55 AP, +20 เร่งสกิล, +50% ฟื้นฟูมานา, +5% วิ่งไว • ช่อง Active | +55 AP, +20 เร่งสกิล, +4% ความเร็วเคลื่อนที่, +50% ฟื้นฟูมานา • ช่อง Active |
| passiveNameEn | Active: Inspiring Command | Inspiring Speech (Active) |
| passiveNameTh | กดใช้: เร่งสปีดทั้งทีม 30% | Inspiring Speech (Active) |
| passiveDescEn | Active (60s CD): Grants +30% Move Speed to you and nearby allies for 4s to engage or disengage fights. | Grant nearby allies champions 30% Move Speed for 4 seconds. (60s Cooldown) |
| passiveDescTh | กดใช้ (CD 60 วิ): เพิ่มความเร็วเคลื่อนที่ให้ตัวเองและเพื่อนรอบข้าง +30% นาน 4 วิ | กดใช้: แชมเปี้ยนฝ่ายเดียวกันรอบตัวได้ความเร็วเคลื่อนที่ +30% นาน 4 วิ (คูลดาวน์ 60 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Locket of the Iron Solari (`locket_enchant`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +200 HP, +30 Armor, +30 MR, +10 AH • Active Slot | +300 HP, +30 Armor, +30 Magic Resist, +10 Ability Haste • Active Slot |
| statsSummaryTh | +200 เลือด, +30 เกราะ, +30 ต้านเวท, +10 เร่งสกิล • ช่อง Active | +300 เลือด, +30 เกราะ, +30 ต้านเวท, +10 เร่งสกิล • ช่อง Active |
| passiveNameEn | Active: Devotion Team Shield | Locket (Active) |
| passiveNameTh | กดใช้: แจกโล่ทั้งทีมรอบตัว | Locket (Active) |
| passiveDescEn | Active (60s CD): Grants you and nearby allies a 250–370 shield for 2.5s against AoE burst combos. | Grants a shield to yourself and nearby allied champions that each absorbs 250-370 damage for 2.5 seconds. (60s Cooldown) This effect is reduced by 50% if the target has been affected by another Locket in the last 20 seconds. |
| passiveDescTh | กดใช้ (CD 60 วิ): แจกโล่ 250–370 หน่วยให้ทั้งทีมรอบตัว 2.5 วิ กันดาเมจเบิร์สหมู่ในทีมไฟต์ | กดใช้: ให้โล่ตัวเองและเพื่อนรอบตัวคนละ 250-370 นาน 2.5 วิ (คูลดาวน์ 60 วิ) ลดลง 50% ถ้าเป้าหมายเพิ่งได้ Locket อื่นใน 20 วิ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Hextech Rocketbelt (`protobelt_enchant`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +75 AP, +300 HP, +15 AH • Active Slot | +70 AP, +300 HP, +20 Ability Haste • Active Slot |
| statsSummaryTh | +75 AP, +300 เลือด, +15 เร่งสกิล • ช่อง Active | +70 AP, +300 เลือด, +20 เร่งสกิล • ช่อง Active |
| passiveNameEn | Active: Supersonic Dash | Protobelt (Active) |
| passiveNameTh | กดใช้: พุ่งยิงมิสไซล์เวท | Protobelt (Active) |
| passiveDescEn | Active (45s CD): Dash forward and unleash a cone of magic bolts for extra engage reach or burst. | Dash forward and unleash a cone of missiles, dealing 110 plus 15% Ability Power magic damage. (30s Cooldown) If champions or monsters are hit by more than one missile, missiles after the first will deal only 10% damage. |
| passiveDescTh | กดใช้ (CD 45 วิ): พุ่งไปด้านหน้าพร้อมยิงกระสุนเวทช่วยเปิดไฟต์หรือปิดคิล | กดใช้: พุ่งไปข้างหน้าและยิงจรวดเป็นรูปกรวย ทำดาเมจเวท 110 + 15% AP (คูลดาวน์ 30 วิ) จรวดลูกที่สองขึ้นไปที่โดนเป้าเดิมทำดาเมจแค่ 10% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Mortal Reminder (`mortal_reminder`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Grievous Wounds + Armor Pen | Sepsis |
| passiveNameTh | ตัดฮีล 40-60% + เจาะเกราะ | Sepsis |
| passiveDescEn | Applies Grievous Wounds AND grants percentage Armor Penetration—crushes healing bruisers and tanks. | Physical damage dealt to enemy champions applies 50% Grievous Wounds for 3 seconds. Grievous Wounds reduces the effectiveness of Healing and Regeneration effects. |
| passiveDescTh | ตัดฮีลศัตรูพร้อมเจาะเกราะ 30% แก้ทางทั้งตัวฮีลแรงและแทงค์เกราะหนาในชิ้นเดียว | ดาเมจกายภาพใส่แชมเปี้ยนติด Grievous Wounds 50% (ลดการฮีล) นาน 3 วิ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Chempunk Chainsword (`chempunk_chainsword`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +45 AD, +250 HP, +15 AH | +45 AD, +400 HP, +15 Ability Haste |
| statsSummaryTh | +45 AD, +250 HP, +15 เร่งสกิล | +45 AD, +400 เลือด, +15 เร่งสกิล |
| passiveNameEn | Fighter Anti-Heal | Punishment |
| passiveNameTh | ตัดฮีลสำหรับไฟต์เตอร์/แอสซาซิน | Punishment |
| passiveDescEn | Applies Grievous Wounds on physical damage while giving fighter HP & haste. | Dealing physical damage to enemy champions applies 50% Grievous Wounds for 3 seconds. Grievous Wounds reduces the effectiveness of Healing and Regeneration effects. |
| passiveDescTh | ตัดฮีลศัตรูเมื่อทำดาเมจกายภาพ พร้อมเลือดและเร่งสกิลสำหรับไฟต์เตอร์ | ดาเมจกายภาพใส่แชมเปี้ยนติด Grievous Wounds 50% (ลดการฮีล) นาน 3 วิ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Morellonomicon (`morellonomicon`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +70 AP, +150 HP, +15 AH | +75 AP, +300 HP, +15 Ability Haste |
| statsSummaryTh | +70 AP, +150 HP, +15 เร่งสกิล | +75 AP, +300 เลือด, +15 เร่งสกิล |
| passiveNameEn | AP Grievous Wounds | Affliction |
| passiveNameTh | ตัดฮีลสายเวท | Affliction |
| passiveDescEn | Inflicts Grievous Wounds on magic damage—essential for mages/supports vs healing. | Dealing magic damage to enemy champions inflicts 50% Grievous Wounds for 3 seconds. Grievous Wounds reduces the effectiveness of Healing and Regeneration effects. |
| passiveDescTh | สกิลเวทโดนศัตรูแล้วติดตัดฮีลทันที ราคาคุ้มค่าสำหรับเมจและซัพพอร์ต | ดาเมจเวทใส่แชมเปี้ยนติด Grievous Wounds 50% (ลดการฮีล) นาน 3 วิ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Thornmail (`thornmail`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Thorns + Anti-Heal | Thorns / Entwine |
| passiveNameTh | สะท้อนดาเมจ + ตัดฮีล | Thorns / Entwine |
| passiveDescEn | Reflects damage and applies Grievous Wounds when enemies auto-attack or get immobilized. | Thorns: When struck by an attack, deal 20 + 6% bonus Armor + 1% bonus Health magic damage to the attacker. Entwine: Apply 50% Grievous Wounds to enemy champions for 3 seconds when stuck by their attacks or dealing damage to them. Grievous Wounds reduces the effectiveness of Healing and Regeneration effects. |
| passiveDescTh | สะท้อนดาเมจและตัดฮีลเมื่อถูกตีหรือเมื่อทำ CC ใส่ศัตรู แก้แครี่ดูดเลือดและตัวฮีล | Thorns: เมื่อโดนโจมตีปกติ สะท้อนดาเมจเวท 20 + 6% เกราะโบนัส + 1% เลือดโบนัส ใส่ผู้โจมตี Entwine: เมื่อโดนโจมตีหรือทำดาเมจใส่แชมเปี้ยน จะติด Grievous Wounds 50% (ลดการฮีล) นาน 3 วิ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Frozen Heart (`frozen_heart`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameTh | ออร่าลดความเร็วโจมตีศัตรู | Winter's Caress |
| passiveDescEn | Reduces nearby enemies' Attack Speed up to 36%—devastating vs auto-attack carries. | All enemy champions within 650 units lose 25% Attack Speed. |
| passiveDescTh | ลดความเร็วโจมตีศัตรูรอบข้างสูงสุด 36% ตัดจังหวะแครี่และไฟต์เตอร์ตีไว | แชมเปี้ยนศัตรูในระยะ 650 หน่วยความเร็วโจมตีลดลง 25% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Randuin's Omen (`randuins_omen`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +65 Armor, +400 HP | +400 HP, +75 Armor |
| statsSummaryTh | +65 เกราะ, +400 พลังชีวิต | +400 เลือด, +75 เกราะ |
| passiveNameEn | Crit Counter + Determination | Resilience / Countercurrent |
| passiveNameTh | ลดแรงคริ + ฟื้นเลือดจากคริ | Resilience / Countercurrent |
| passiveDescEn | Reduces critical strike damage taken and heals from stored stacks—counters crit carries. | Resilience: Critically Struck deal 30% less damage to you. Countercurrent: Gain 1 stacks of Countercurrent when Critically Struck by physical damage. Each stuck grants 5% Movement Speed and 5% slow resist. Max 4 stacks. |
| passiveDescTh | ลดดาเมจคริติคอลและคืนเลือดเมื่อโดนคริ เหมาะสุดเมื่อเจอ Yasuo, Jinx, Caitlyn | Resilience: ดาเมจคริติคอลที่ได้รับลดลง 30% Countercurrent: โดนคริติคอลกายภาพได้ 1 สแตค สแตคละ +5% ความเร็วเคลื่อนที่และต้านสโลว์ 5% สูงสุด 4 สแตค |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Force of Nature (`force_of_nature`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +55 Magic Resist, +350 HP, +5% MS | +400 HP, +60 Magic Resist, +4% Move Speed |
| statsSummaryTh | +55 ต้านเวท, +350 พลังชีวิต, +5% วิ่งไว | +400 เลือด, +60 ต้านเวท, +4% ความเร็วเคลื่อนที่ |
| passiveNameEn | 25% Magic Damage Reduction | Absorb |
| passiveNameTh | ลดความเสียหายเวท 25% เมื่อเต็มสแต็ก | Absorb |
| passiveDescEn | Stacks absorb magic damage and grant -25% magic damage taken plus move speed. | Taking magic damage from enemy champions grants 1 Steadfast stack for 7 seconds, up to 4; dealing damage to enemy champions refreshes it. At max stacks, gain 6% Movement Speed and 70 bonus Magic Resist. |
| passiveDescTh | สะสมครบสแต็กแล้วลดดาเมจเวททั้งหมดลง 25% พร้อมวิ่งไว แก้ทางทีมเวทหนัก | โดนดาเมจเวทจากแชมเปี้ยนได้ 1 สแตค (7 วิ) สูงสุด 4 ทำดาเมจใส่แชมเปี้ยนเพื่อต่อเวลา เมื่อเต็มได้ความเร็วเคลื่อนที่ +6% และต้านเวทโบนัส +70 |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Maw of Malmortius (`maw_of_malmortius`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Lifeline Magic Shield | Lifeline |
| passiveNameTh | โล่กันเวทอัตโนมัติ + Omnivamp | Lifeline |
| passiveDescEn | Absorbs magic burst and grants omnivamp for AD fighters/carries vs heavy AP. | Upon taking Magic Damage that would reduce your Health to below 35%, gain +10% Omni Vamp. until the end of combat and a magic shield that absorbs 220-530 Magic Damage for 3s. (70s Cooldown) |
| passiveDescTh | กางโล่กันเบิร์สเวททันทีเมื่อโดนดาเมจเวทแรงและเพิ่มดูดเลือด | โดนดาเมจเวทจนเลือดต่ำกว่า 35% ได้โล่กันเวท 220-530 นาน 3 วิ และ Omnivamp +10% จนจบการต่อสู้ (คูลดาวน์ 70 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Wit's End (`wits_end`)

Source: WrTrueMeta (https://wrtruemeta.com); official in-game name (Riot notes / WrTrueMeta)

| field | old | new |
|---|---|---|
| nameEn | Wit's End | At Wit's End |
| nameTh | Wit's End | At Wit's End |
| statsSummaryEn | +45% AS, +50 Magic Resist | +45 Magic Resist, +50% Attack Speed, +20% Tenacity |
| statsSummaryTh | +45% ความเร็วโจมตี, +50 ต้านเวท | +45 ต้านเวท, +50% ความเร็วโจมตี, +20% Tenacity |
| passiveNameEn | Fray On-Hit + Heal | At Wit's End |
| passiveNameTh | ตีไว + กันเวท + โบนัสเวท | At Wit's End |
| passiveDescEn | High Magic Resist and attack speed with healing below 50% HP—great on ADCs/on-hit. | Basic attacks deal 40 bonus magic damage on hit. |
| passiveDescTh | เพิ่มความเร็วโจมตีและต้านเวทสูงมาก ช่วยให้แครี่ไม่ตายจากเบิร์สเวท | การโจมตีทำดาเมจเวทเพิ่ม 40 |
| counterTags | ['ANTI_AP_BURST'] | ['ANTI_AP_BURST', 'TENACITY'] |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Death's Dance (`deaths_dance`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +40 AD, +40 Armor, +15 AH | +50 AD, +45 Armor, +15 Ability Haste |
| statsSummaryTh | +40 AD, +40 เกราะ, +15 เร่งสกิล | +50 AD, +45 เกราะ, +15 เร่งสกิล |
| passiveNameEn | Stagger Bleed + Reset Heal | Defy / Cauterize |
| passiveNameTh | หน่วงดาเมจกายภาพ + ฮีลเมื่อคิล | Defy / Cauterize |
| passiveDescEn | Delays 30% of physical burst into bleed and cleanses it on takedowns. | Defy: If a champion you damaged within the last 3 seconds dies, the stored Cauterize damage is cleansed and you heal over 2 seconds for 90% bonus Attack Damage. Cauterize: Store 30% of physical and magic damage taken (12% for ranged champions) and take it as true damage over 3 seconds instead. |
| passiveDescTh | หน่วงดาเมจกายภาพที่โดนทันที 30% และล้างเลือดไหลพร้อมฮีลเมื่อคิลหรือช่วยคิลได้ | Defy: ถ้าแชมเปี้ยนที่ทำดาเมจใส่ภายใน 3 วิตาย จะล้างดาเมจที่ Cauterize เก็บไว้ และฟื้นเลือด 90% bonus AD ใน 2 วิ Cauterize: เก็บดาเมจกายภาพและเวทที่ได้รับ 30% (ระยะไกล 12%) แล้วค่อย ๆ รับเป็นดาเมจจริงใน 3 วิ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Guardian Angel (`guardian_angel`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +40 AD, +40 Armor | +45 AD, +40 Armor |
| statsSummaryTh | +40 AD, +40 เกราะ | +45 AD, +40 เกราะ |
| passiveNameTh | ชุบชีวิต 1 ครั้ง | Resurrect |
| passiveDescEn | Revives you after lethal damage—vital late-game insurance vs assassins. | Upon taking lethal damage, restores 50% Health and 100% Mana after 4 seconds of stasis. (180s Cooldown) |
| passiveDescTh | ชุบชีวิตหลังตาย ป้องกันโดนล้วงตายก่อนเปิดไฟต์ใหญ่ช่วงท้ายเกม | เมื่อโดนดาเมจถึงตาย จะเข้าสถานะ Stasis 4 วิ แล้วฟื้นเลือด 50% และมานา 100% (คูลดาวน์ 180 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Serylda's Grudge (`seryldas_grudge`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +40 AD, +15 AH, +30% Armor Pen | +50 AD, +15 Ability Haste, +35% Armor Pen |
| statsSummaryTh | +40 AD, +15 เร่งสกิล, +30% เจาะเกราะ | +50 AD, +15 เร่งสกิล, +35% เจาะเกราะ |
| passiveNameEn | Ability Slow + Armor Pen | Icy |
| passiveNameTh | สกิลสโลว์ 30% + เจาะเกราะ 30% | Icy |
| passiveDescEn | Abilities slow enemies and shred high armor—strong vs tanks and kiting fighters. | Damaging active abilities and empowered attacks slow enemies below 60% current Health by 30% Movement Speed for 1 second. |
| passiveDescTh | ทุกสกิลติดสโลว์ 30% และเจาะเกราะ 30% แก้ทางแทงค์และตัววิ่งไล่ | สกิลที่ทำดาเมจและการโจมตีเสริมพลังสโลว์ศัตรูที่เลือดต่ำกว่า 60% ลง 30% นาน 1 วิ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Liandry's Torment (`liandrys_torment`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +70 AP, +300 HP | +60 AP, +300 HP |
| statsSummaryTh | +70 AP, +300 เลือด | +60 AP, +300 เลือด |
| passiveNameEn | Max-HP Burn | Torment / Madness |
| passiveNameTh | เผาตาม % เลือดสูงสุด | Torment / Madness |
| passiveDescEn | Burns enemies for max-HP magic damage over time—punishes Heartsteel tanks. | Torment: Damaging abilities and empowered attacks burn enemies for 2% max Health magic damage for 3 seconds. Madness: Deals 2% more damage for each second in combat against champions, capped at 6% after 3 seconds. |
| passiveDescTh | เผาศัตรูตาม % เลือดสูงสุด เหมาะอย่างยิ่งเมื่อเจอแทงค์เลือดเยอะ | Torment: สกิลที่ทำดาเมจและการโจมตีเสริมพลังเผาศัตรู 2% ของเลือดสูงสุดเป็นดาเมจเวท นาน 3 วิ Madness: ต่อสู้กับแชมเปี้ยนทุกวินาทีทำดาเมจเพิ่ม 2% สูงสุด 6% หลัง 3 วิ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Archangel's Staff (`archangels_staff`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +35 AP, +500 Mana, +20 AH | +60 AP, +25 Ability Haste, +500 Mana |
| statsSummaryTh | +35 พลังเวท, +500 มานา, +20 เร่งสกิล | +60 AP, +25 เร่งสกิล, +500 มานา |
| passiveNameEn | Awe & Lifeline | Awe / Mana Charge |
| passiveNameTh | Awe และ Lifeline โล่ป้องกัน | Awe / Mana Charge |
| passiveDescEn | Grants bonus AP based on max mana. Transforms into Seraph's Embrace at maximum mana stacks for a protective shield. | Awe: Grants Ability Power equal to 1% Mana max Mana and refunds 25% Mana of all Mana spent. Mana Charge: Increases max Mana by 14 every time Mana is spent. Caps at 700 bonus Mana, transforming Archangel's Staff into Seraph's Embrace. Triggers up to 3 times every 10 seconds. You may only carry one Tear of the Goddess item at a time. |
| passiveDescTh | เพิ่ม AP ตามมานาสูงสุด และเปลี่ยนเป็น Seraph's Embrace สร้างโล่ป้องกันเมื่อพลังชีวิตต่ำ | Awe: ได้ AP เท่ากับ 1% ของมานาสูงสุด และคืนมานา 25% ของที่ใช้ Mana Charge: ใช้มานาแล้วมานาสูงสุด +14 สูงสุด 700 แล้วเปลี่ยนเป็น Seraph's Embrace (ทำงานได้ 3 ครั้งต่อ 10 วิ) ถือไอเทมสาย Tear ได้ชิ้นเดียว |
| counterTags | ['BURST_SHIELD', 'MAGIC_PEN'] | ['BURST_SHIELD'] |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Duskblade of Draktharr (`duskblade_draktharr`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +55 AD, +15 Armor Pen, +15 AH | +55 AD, +10 Ability Haste, +18 Armor Pen |
| statsSummaryTh | +55 พลังโจมตี, +15 เจาะเกราะ, +15 เร่งสกิล | +55 AD, +10 เร่งสกิล, +18 เจาะเกราะ |
| passiveNameTh | Nightstalker ลอบสังหาร | Nightstalker |
| passiveDescEn | Being unseen empowers your next attack against champions to deal bonus physical damage and slow them. | The first attack against a champion deals 60-160 bonus physical damage and slows them by 99% for 0.35s (10s cooldown). Champion takedowns refresh cooldown. |
| passiveDescTh | เมื่ออยู่นอกระยะสายตา การโจมตีถัดไปใส่แชมเปี้ยนจะสร้างโบนัสดาเมจและสโลว์ศัตรู | การโจมตีแรกใส่แชมเปี้ยนทำดาเมจกายภาพเพิ่ม 60-160 และสโลว์ 99% นาน 0.35 วิ (คูลดาวน์ 10 วิ) มีส่วนร่วมฆ่าแชมเปี้ยนแล้วรีเซ็ตคูลดาวน์ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### The Collector (`collector`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +40 AD, +25% Crit Rate, +10 Armor Pen | +50 AD, +25% Crit, +10 Armor Pen |
| statsSummaryTh | +40 พลังโจมตี, +25% อัตราคริ, +10 เจาะเกราะ | +50 AD, +25% อัตราคริ, +10 เจาะเกราะ |
| passiveNameTh | Death and Taxes ปลิดชีพ | Death and Taxes |
| passiveDescEn | Executes enemies that you damage below 5% max health and grants bonus gold. | Damaging an enemy champion and leaving them below 5% of their max Health executes them, permanently raising the execute threshold by 0.1% of max Health and granting 25 bonus gold. |
| passiveDescTh | ประหารชีวิตศัตรูที่พลังชีวิตลดลงต่ำกว่า 5% ทันทีและมอบทองโบนัส | ทำดาเมจจนแชมเปี้ยนเหลือเลือดต่ำกว่า 5% จะประหารทันที เพิ่มเกณฑ์ประหารถาวร 0.1% และได้ทองเพิ่ม 25 |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Iceborn Gauntlet (`iceborn_gauntlet`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Spellblade Frost | Spellblade |
| passiveNameTh | Spellblade ลานน้ำแข็ง | Spellblade |
| passiveDescEn | Casting an ability enhances your next attack to deal area physical damage and generate a slowing ice field. | Using an ability causes your next attack within 10 seconds to deal bonus physical damage equal to (100% base AD + 25% Bonus Armor ) in an area and creates an icy field for 2 seconds that slows by 30%. Armor increases the size of the icy field. (1.5s Cooldown) Damage is reduced vs structures. |
| passiveDescTh | หลังกดใช้สกิล การโจมตีถัดไปจะสร้างดาเมจกระจายและสร้างลานน้ำแข็งสโลว์ศัตรู | หลังใช้สกิล การโจมตีครั้งถัดไปภายใน 10 วิ ทำดาเมจกายภาพเป็นวงกว้าง 100% AD พื้นฐาน + 25% เกราะโบนัส และสร้างพื้นน้ำแข็งสโลว์ 30% นาน 2 วิ (คูลดาวน์ 1.5 วิ) ดาเมจใส่สิ่งก่อสร้างลดลง |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Manamune (`manamune`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +25 AD, +900 Mana, +10 AH | +40 AD, +15 Ability Haste, +500 Mana |
| statsSummaryTh | +25 พลังโจมตี, +900 มานา, +10 เร่งสกิล | +40 AD, +15 เร่งสกิล, +500 มานา |
| passiveNameEn | Awe & Shock | Awe / Mana Charge |
| passiveNameTh | Awe และ Shock โบนัสพลังโจมตี | Awe / Mana Charge |
| passiveDescEn | Grants bonus AD based on max mana and transforms into Muramana upon stacking. | Awe: Grants Attack Damage equal to 2% of max Mana and refunds 15% of all Mana spent. Mana Charge: Attacks and Mana expenditure grant 14 max Mana, up to 700, at which point Manamune transforms into Muramana. Triggers up to 3 times every 10 seconds. You may only carry one Tear of the Goddess item at a time. |
| passiveDescTh | เพิ่มพลังโจมตีตามมานาสูงสุด และเปลี่ยนเป็น Muramana สร้างโบนัสดาเมจกายภาพเมื่อเก็บสแต็กครบ | Awe: ได้ AD เท่ากับ 2% ของมานาสูงสุด และคืนมานา 15% ของที่ใช้ Mana Charge: โจมตีและใช้มานาแล้วมานาสูงสุด +14 สูงสุด 700 แล้วเปลี่ยนเป็น Muramana (ทำงานได้ 3 ครั้งต่อ 10 วิ) ถือไอเทมสาย Tear ได้ชิ้นเดียว |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Zeke's Convergence (`zekes_convergence`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +40 Armor, +40 MR, +150 Mana, +10 AH | +300 HP, +25 Armor, +25 Magic Resist, +10 Ability Haste |
| statsSummaryTh | +40 เกราะ, +40 ต้านเวท, +150 มานา, +10 เร่งสกิล | +300 เลือด, +25 เกราะ, +25 ต้านเวท, +10 เร่งสกิล |
| passiveNameEn | Harbinger Tempest | Converge / Frostfire Tempest |
| passiveNameTh | Harbinger พายุน้ำแข็งไฟ | Converge / Frostfire Tempest |
| passiveDescEn | Casting your ultimate surrounds you with a frost storm that burns and slows nearby enemies. | Converge: Gain 10 ultimate Ability Haste. Frostfire Tempest: Casting your ultimate deals 150 magic damage and slows nearby enemies by 30% over 5 seconds. With no enemy champion in range, the effect waits up to 5 seconds for one. |
| passiveDescTh | เมื่อกดใช้อัลติเมต จะสร้างพายุน้ำแข็งรอบตัว เผาไหม้และสโลว์ศัตรูรอบข้างอย่างต่อเนื่อง | Converge: ได้ Ability Haste ของอัลติ +10 Frostfire Tempest: ใช้อัลติแล้วทำดาเมจเวท 150 และสโลว์ศัตรูรอบตัว 30% ใน 5 วิ ถ้าไม่มีแชมเปี้ยนศัตรูในระยะ จะรอทำงานได้นานสุด 5 วิ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Titanic Hydra (`titanic_hydra`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +550 HP, +15 AD | +40 AD, +450 HP |
| statsSummaryTh | +550 HP, +15 พลังโจมตี (AD) | +40 AD, +450 เลือด |
| passiveNameEn | Colossus & Cleave | Cleave |
| passiveNameTh | Colossus & Cleave (ฟันกระจายตามเลือด) | Cleave |
| passiveDescEn | Grants bonus AD equal to 2.5% bonus HP; basic attacks unleash a shockwave dealing area physical damage scaling with max HP. | Every 1.75 seconds, your next attack deals bonus physical damage equal to 25 + 3% bonus Health (also applies to turrets), creating a shockwave that deals physical damage equal to 80 + 10% bonus Health to enemies behind the target. Ranged champions deal 75% of the damage. |
| passiveDescTh | ได้รับ AD เพิ่มตาม HP โบนัส และตีปกติปล่อยคลื่นกระแทกเป็นวงกว้างแรงตามพลังชีวิตสูงสุด | ทุก 1.75 วิ การโจมตีครั้งถัดไปทำดาเมจกายภาพเพิ่ม 25 + 3% เลือดโบนัส (ใช้กับป้อมได้) และปล่อยคลื่นกระแทก 80 + 10% เลือดโบนัส ใส่ศัตรูด้านหลังเป้า แชมป์ระยะไกลทำได้ 75% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Sundered Sky (`sundered_sky`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +40 AD, +300 HP, +15 AH | +40 AD, +350 HP, +15 Ability Haste |
| statsSummaryTh | +40 AD, +300 HP, +15 เร่งสกิล | +40 AD, +350 เลือด, +15 เร่งสกิล |
| passiveNameTh | Lightshield Strike (คริ+ฮีลฮิตแรก) | Lightshield Strike |
| passiveDescEn | First basic attack against each champion critically strikes for 160% damage and heals you for missing health. | The first attack against an enemy champion deals Critically Strikes (6s cooldown per target), dealing 160% damage and restores Health (equal to 125% base Attack Damage + 6% of missing Health to you. |
| passiveDescTh | การตีปกติครั้งแรกใส่ศัตรูแต่ละตัวจะติดคริติคอล 160% และฟื้นฟู HP ตามพลังชีวิตที่เสียไป | การโจมตีแรกใส่แชมเปี้ยนแต่ละตัวคริติคอลแน่นอน ทำดาเมจ 160% และฟื้นเลือด 125% AD พื้นฐาน + 6% เลือดที่หายไป (คูลดาวน์ 6 วิ ต่อเป้าหมาย) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Spear of Shojin (`spear_of_shojin`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +50 AD, +300 HP, +25 AH | +40 AD, +450 HP |
| statsSummaryTh | +50 AD, +300 HP, +25 เร่งสกิล | +40 AD, +450 เลือด |
| passiveNameEn | Dragonforce & Focused Will | Dragonforce / Focused Will |
| passiveNameTh | Dragonforce (สกิลแรงขึ้น+เร่งสกิล) | Dragonforce / Focused Will |
| passiveDescEn | Increases basic ability haste by 15 and ramps ability damage up to 12% during extended skirmishes. | Dragonforce: Gain 20 Basic Ability Haste. Focused Will: Dealing damage to monsters or enemies with abilities increases your champion’s ability and passive damage by 3% for 6s. (Stacks 4 times). |
| passiveDescTh | เพิ่ม Ability Haste ให้สกิล 1-3 และเพิ่มดาเมจสกิลสูงสุด 12% เมื่อต่อสู้ต่อเนื่อง | Dragonforce: ได้ Ability Haste ของสกิลพื้นฐาน +20 Focused Will: ทำดาเมจด้วยสกิลใส่ศัตรูหรือมอนสเตอร์ เพิ่มดาเมจสกิลและพาสซีฟ 3% นาน 6 วิ ซ้อนได้ 4 ครั้ง |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Oceanid's Trident (`oceanids_trident`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +80 AP, +200 HP, +10 AH, +7% Magic Pen | +80 AP, +200 HP, +10 Ability Haste |
| statsSummaryTh | +80 AP, +200 เลือด, +10 เร่งสกิล, +7% เจาะเวท | +80 AP, +200 เลือด, +10 เร่งสกิล |
| passiveNameEn | Lethal Weapon (Anti-Shield) | Lethal Weapon |
| passiveNameTh | Lethal Weapon (ตัดโล่ศัตรู) | Lethal Weapon |
| passiveDescEn | Ability damage reduces enemy champions' shields by 50% (melee) or 35% (ranged) for 3 seconds. | Dealing ability damage to an enemy champion reduces any shields they gain for 3 seconds. Area of effect abilities apply (5% of bonus AP + 25)% shield reduction, capped at 45%; while single target abilities apply (5% of bonus AP + 40)% shield reduction, capped at 60%. When you damage an enemy who is unaffected by Lethal Weapon, all shields on them are reduced by the same values. |
| passiveDescTh | ดาเมจสกิลช่วยลดความหนาโล่ป้องกันของศัตรูลง 35%-50% นาน 3 วินาที แก้ทางซัพพอร์ตแจกโล่ | ดาเมจสกิลใส่แชมเปี้ยนลดโล่ที่เป้าได้รับ 3 วิ สกิลวงกว้างลด (25 + 5% bonus AP)% สูงสุด 45% สกิลเป้าเดี่ยวลด (40 + 5% bonus AP)% สูงสุด 60% และลดโล่ที่มีอยู่แล้วด้วยค่าเดียวกัน |
| counterTags | ['MAGIC_PEN'] | [] |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Staff of Flowing Water (`staff_of_flowing_water`)

Source: WrTrueMeta (https://wrtruemeta.com); official in-game name (Riot notes / WrTrueMeta)

| field | old | new |
|---|---|---|
| nameEn | Staff of Flowing Water | Staff of Flowing Waters |
| nameTh | Staff of Flowing Water | Staff of Flowing Waters |
| cost | 2500 | 2400 |
| statsSummaryEn | +65 AP, +350 Mana, +20 AH | +50 AP, +10 Ability Haste, +50% Mana Regen, +8% Heal/Shield Power |
| statsSummaryTh | +65 AP, +350 มานา, +20 เร่งสกิล | +50 AP, +10 เร่งสกิล, +50% ฟื้นฟูมานา, +8% พลังฮีลและโล่ |
| passiveNameTh | Rapids (บัฟ AP+เร่งสกิลเมื่อฮีล/โล่) | Rapids |
| passiveDescEn | Healing or shielding an ally grants both you and the ally +30-45 AP and +20 Ability Haste for 4s. | Healing or shielding an allied champion other than yourself empowers you both for 6 seconds, granting 40 Ability Power and 15 Ability Haste. |
| passiveDescTh | เมื่อฮีลหรือใส่โล่ให้เพื่อนร่วมทีม จะเพิ่ม AP และ Ability Haste ให้ทั้งคู่ 4 วินาที | ฮีลหรือให้โล่เพื่อน (ไม่รวมตัวเอง) จะเสริมพลังทั้งคู่ 6 วิ ได้ AP +40 และ Ability Haste +15 |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Imperial Mandate (`imperial_mandate`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +40 AP, +200 HP, +20 AH | +60 AP, +20 Ability Haste, +50% Mana Regen |
| statsSummaryTh | +40 AP, +200 HP, +20 เร่งสกิล | +60 AP, +20 เร่งสกิล, +50% ฟื้นฟูมานา |
| passiveNameEn | Coordinated Fire | Control / Command |
| passiveNameTh | Coordinated Fire (ตีจุดแตกโบนัสดาเมจ) | Control / Command |
| passiveDescEn | Slowing or immobilizing an enemy marks them; ally attacks detonate the mark for bonus magic damage and move speed. | Control: Crowd control abilities gain 20 Ability Haste. Command: Crowd controlling an enemy champion marks them for 4 seconds, and they take 7% increased damage while marked. |
| passiveDescTh | สกิลสโลว์หรือหยุดศัตรูจะแปะเครื่องหมาย ให้เพื่อนร่วมทีมตีระเบิดทำดาเมจเวทเสริมและได้ความเร็วเคลื่อนที่ | Control: สกิลที่มี CC ได้ Ability Haste +20 Command: ติด CC แชมเปี้ยนศัตรูจะทำเครื่องหมาย 4 วิ เป้าหมายรับดาเมจเพิ่ม 7% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Terminus (`terminus`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Juxtaposition (Armor & Magic Pen) | Shadow / Juxtaposition |
| passiveNameTh | Juxtaposition (สลับตีเพิ่มเกราะ/เจาะเกราะ) | Shadow / Juxtaposition |
| passiveDescEn | Alternates Light and Dark attacks, granting up to 24 Armor/MR and 30% Armor & Magic Penetration. | Shadow: Attacks deal 30 bonus magic damage on hit. Juxtaposition: Alternate between Light and Dark on hit. Light grants 5-8 Armor and Magic Resist; Dark grants 10% Armor Penetration and 10% Magic Penetration. Each stacks up to 3 times. |
| passiveDescTh | การตีปกติสลับโหมดแสง/มืด เพิ่มเกราะ/ต้านเวทและเจาะเกราะ+เจาะเวทสูงสุด 30% ในไฟต์ยาว | Shadow: การโจมตีทำดาเมจเวทเพิ่ม 30 Juxtaposition: สลับแสง/มืดทุกการโจมตี แสงให้เกราะและต้านเวท 5-8 มืดให้เจาะเกราะและเจาะต้านเวท 10% แต่ละแบบซ้อนได้ 3 ครั้ง |
| counterTags | ['ARMOR_PEN', 'ANTI_TANK_PCT_HP'] | ['ARMOR_PEN', 'ANTI_TANK_PCT_HP', 'MAGIC_PEN'] |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Runaan's Hurricane (`runaans_hurricane`)

Source: WrTrueMeta (https://wrtruemeta.com); Riot 7.3: [New] Movement Speed 4% (missing in WrTrueMeta)

| field | old | new |
|---|---|---|
| statsSummaryEn | +45% Attack Speed, +25% Crit Rate, +5% MS | +40% Attack Speed, +25% Crit, +4% Move Speed |
| statsSummaryTh | +45% ความเร็วโจมตี, +25% อัตราคริ, +5% วิ่งไว | +40% ความเร็วโจมตี, +25% อัตราคริ, +4% ความเร็วเคลื่อนที่ |
| passiveNameTh | Wind's Fury (ยิงกระจาย 2 เป้าหมาย) | Wind's Fury |
| passiveDescEn | Basic attacks fire 2 secondary bolts at nearby enemies that apply on-hit effects and can critically strike. | Attacks fire mini bolts at 2 nearby targets on hit, each dealing 55% physical damage Attack Damage. The bolts can Critically Strike and apply on-hit effects. |
| passiveDescTh | การยิงปกติจะปล่อยลูกศรเสริมโดนศัตรูใกล้เคียงอีก 2 เป้าหมาย พร้อมติดเอฟเฟกต์ On-Hit และคริติคอล | การโจมตียิงลูกธนูเล็กใส่ศัตรูใกล้เคียง 2 ตัว ลูกละ 55% ของ AD เป็นดาเมจกายภาพ คริติคอลและติดเอฟเฟกต์ On-hit ได้ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Edge of Night (`edge_of_night`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +50 AD, +250 HP, +8 Armor Pen | +50 AD, +250 HP, +12 Armor Pen |
| statsSummaryTh | +50 AD, +250 HP, +8 เจาะเกราะ | +50 AD, +250 เลือด, +12 เจาะเกราะ |
| passiveNameEn | Annul (Spell Shield) | Annul |
| passiveNameTh | Annul (โล่กันสกิล) | Annul |
| passiveDescEn | Grants a passive spell shield that blocks the next enemy ability—ideal for assassins diving into CC. | Grants a spell shield that blocks the next hostile ability. This spell shield refreshes upon leaving combat with enemy champions. (35 second cooldown) |
| passiveDescTh | สร้างโล่กันสกิลศัตรู 1 ครั้ง ช่วยให้สายแอสซาซินพุ่งล้วงโดยไม่โดน CC สวนทันที | ได้โล่กันสกิลที่บล็อกสกิลศัตรูครั้งถัดไป รีเฟรชเมื่อออกจากการต่อสู้กับแชมเปี้ยน (คูลดาวน์ 35 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Gluttonous Greaves (`gluttonous_greaves`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Balance of Power & Conversion | Balance of Power / Conversion |
| passiveNameTh | Balance of Power + Conversion (ดูดเลือด 5%–10%) | Balance of Power / Conversion |
| passiveDescEn | Grants +12 AD or +20 AP (Adaptive) and 5% Omnivamp, plus +0.5% per takedown up to 10% total. Upgrades at 10:00+ to Immortal Treads (+1000g). | Balance of Power: Gain 12 Attack Damage or 20 Ability Power (Adaptive). Conversion: Gain 5% Omnivamp. Champion takedowns grant an additional 0.5% Omnivamp, up to 5%. Upgrades at 10:00+ to Immortal Treads (+1000g). |
| passiveDescTh | มอบ +12 AD หรือ +20 AP (ปรับสาย) และดูดเลือดทุกชนิด 5% เพิ่ม +0.5% ต่อการมีส่วนร่วมคิลสูงสุด 10% (อัปเกรดขั้น 3 เป็น Immortal Treads นาที 10:00+ ด้วย 1000g) | Balance of Power: ได้ AD +12 หรือ AP +20 (ปรับตามสาย) Conversion: ได้ Omnivamp 5% มีส่วนร่วมฆ่าแชมเปี้ยนเพิ่มอีกครั้งละ 0.5% สูงสุด +5% (อัปเกรดขั้น 3 เป็น Immortal Treads นาที 10:00+ ด้วย 1000g) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Armored Advance (`armored_advance`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Block + Noxian Endurance | Block / Noxian Endurance |
| passiveNameTh | Block (ลดตีปกติ 10%) + โล่กันกายภาพ | Block / Noxian Endurance |
| passiveDescEn | Tier 3 (unlocks 10:00+, +1000g from Plated Steelcaps): Basic attacks deal 10% reduced damage. Noxian Endurance: Taking physical damage from champions grants a 20–140 (+5% Max HP) physical shield (12s CD). | Block: Basic attacks from champions deal 10% reduced damage to you. Noxian Endurance: Taking physical damage from champions grants a physical shield equal to 20-140 (based on level) + 5% of your max Health. (12s Cooldown) Tier 3 (unlocks 10:00+, +1000g from Plated Steelcaps). |
| passiveDescTh | รองเท้าขั้น 3 (ปลดล็อก 10:00+ อัปจาก Plated Steelcaps +1000g): ลดดาเมจตีปกติจากแชมเปี้ยน 10% และเมื่อรับดาเมจกายภาพจะได้โล่กันกายภาพ 20–140 + 5% Max HP (CD 12 วิ) | Block: ลดดาเมจจากการโจมตีปกติของแชมเปี้ยน 10% Noxian Endurance: โดนดาเมจกายภาพจากแชมเปี้ยนได้โล่กันกายภาพ 20-140 (ตามเลเวล) + 5% เลือดสูงสุด (คูลดาวน์ 12 วิ) รองเท้าขั้น 3 (ปลดล็อก 10:00+ อัปจาก Plated Steelcaps +1000g) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Chainlaced Crushers (`chainlaced_crushers`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Noxian Persistence (Magic Shield) | Noxian Persistence |
| passiveNameTh | Noxian Persistence (โล่กันเวท +30% Tenacity) | Noxian Persistence |
| passiveDescEn | Tier 3 (unlocks 10:00+, +1000g from Mercury's Treads): Taking magic damage from champions grants a 20–140 (+5% Max HP) magic shield (12s CD). Retains +30% Tenacity. | Taking magic damage from champions grants a magic shield equal to 20-140 (based on level) + 5% of your max Health. (12s Cooldown) Tier 3 (unlocks 10:00+, +1000g from Mercury's Treads). |
| passiveDescTh | รองเท้าขั้น 3 (ปลดล็อก 10:00+ อัปจาก Mercury's Treads +1000g): เมื่อรับดาเมจเวทจากแชมเปี้ยนจะได้โล่กันเวท 20–140 + 5% Max HP (CD 12 วิ) พร้อมลดเวลาติด CC +30% | โดนดาเมจเวทจากแชมเปี้ยนได้โล่กันเวท 20-140 (ตามเลเวล) + 5% เลือดสูงสุด (คูลดาวน์ 12 วิ) รองเท้าขั้น 3 (ปลดล็อก 10:00+ อัปจาก Mercury's Treads +1000g) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Gunmetal Greaves (`gunmetal_greaves`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Blessed Blade + Noxian Gait | Noxian Gait / Blessed Blade |
| passiveNameTh | ฮีล +5 HP ต่อฮิต + วิ่งไวหลังตี | Noxian Gait / Blessed Blade |
| passiveDescEn | Tier 3 (unlocks 10:00+, +1000g from Berserker's Greaves): Basic attacks restore 5 HP on hit. Noxian Gait: Basic attacking enemy champions grants burst Move Speed for 2s (10% melee / 7% ranged). | Noxian Gait: Basic attacks against enemy champions grant Movement Speed (10% for melee champions / 7% for ranged champions) for 2 seconds. Blessed Blade: Basic attacks restore 5 Health on hit. Tier 3 (unlocks 10:00+, +1000g from Berserker's Greaves). |
| passiveDescTh | รองเท้าขั้น 3 (ปลดล็อก 10:00+ อัปจาก Berserker's Greaves +1000g): ตีปกติฮีล +5 HP ต่อฮิต และตีแชมเปี้ยนแล้วได้วิ่งไว 2 วิ (ใกล้ +10% / ไกล +7%) ช่วยไคท์และไล่ยิง | Noxian Gait: โจมตีแชมเปี้ยนศัตรูได้ความเร็วเคลื่อนที่ 10% (ระยะใกล้) / 7% (ระยะไกล) นาน 2 วิ Blessed Blade: การโจมตีฟื้นเลือด 5 ต่อครั้ง รองเท้าขั้น 3 (ปลดล็อก 10:00+ อัปจาก Berserker's Greaves +1000g) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Spellslinger's Shoes (`spellslingers_shoes`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Bully (+18 True Dmg to Minions) | Equilibrium / Big Bully |
| passiveNameTh | เจาะเวทคู่ +18 & +8% + ทรูดาเมจมินเนี่ยน | Equilibrium / Big Bully |
| passiveDescEn | Tier 3 (unlocks 10:00+, +1000g from Boots of Mana): Upgrades to +35 AP, +18 flat & +8% Magic Pen, and +100% Mana Regen. Bully deals 18 bonus true damage to minions. | Equilibrium: Champions without Mana gain 50% base Health Regen. Big Bully: Attacks and active abilities deal 18 bonus true damage to minions. Tier 3 (unlocks 10:00+, +1000g from Boots of Mana). |
| passiveDescTh | รองเท้าขั้น 3 (ปลดล็อก 10:00+ อัปจาก Boots of Mana +1000g): ได้ +35 AP, เจาะเวท +18 และ +8%, ฟื้นมานา +100% พร้อมตีปกติ/สกิลทำทรูดาเมจเพิ่ม +18 ใส่มินเนี่ยน | Equilibrium: แชมเปี้ยนที่ไม่ใช้มานาได้ฟื้นฟูเลือดพื้นฐาน 50% Big Bully: การโจมตีและสกิลกดใช้ทำดาเมจจริงเพิ่ม 18 ใส่มินเนี่ยน รองเท้าขั้น 3 (ปลดล็อก 10:00+ อัปจาก Boots of Mana +1000g) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Armorcrusher Boots (`armorcrusher_boots`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Cloudwalker (+20 Out-of-Combat MS) | Cloudwalker |
| passiveNameTh | Cloudwalker: วิ่งไวนอกไฟต์ +20 + เจาะเกราะคู่ | Cloudwalker |
| passiveDescEn | Tier 3 (unlocks 10:00+, +1000g from Boots of Dynamism): Grants +20 AD, +10 flat & +6% Armor Pen, plus +20 out-of-combat Move Speed for faster roams. | Gain 20 out-of combat Move Speed. Tier 3 (unlocks 10:00+, +1000g from Boots of Dynamism). |
| passiveDescTh | รองเท้าขั้น 3 (ปลดล็อก 10:00+ อัปจาก Boots of Dynamism +1000g): เพิ่ม +20 AD, เจาะเกราะ +10 และ +6% พร้อมวิ่งไวนอกการต่อสู้ +20 ช่วยเดินแก๊งไวขึ้น | ได้ความเร็วเคลื่อนที่ +20 ขณะอยู่นอกการต่อสู้ รองเท้าขั้น 3 (ปลดล็อก 10:00+ อัปจาก Boots of Dynamism +1000g) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Crimson Lucidity (`crimson_lucidity`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Summon (20% Spell Haste) + Noxian Haste | Summoned / Noxian Haste |
| passiveNameTh | เร่ง Spell +20% + วิ่งไวหลังใช้สกิล/ฮีล | Summoned / Noxian Haste |
| passiveDescEn | Tier 3 (unlocks 10:00+, +1000g from Ionian Boots): Grants +20% Summoner Spell Haste. Noxian Haste: Damaging champions, healing/shielding allies, or casting a summoner spell grants 10% melee / 8% ranged MS for 4s. | Summoned: Gain 20% Summoner Spell Haste. Noxian Haste: After damaging an enemy champion with an ability, shielding or healing an allied champion, or casting a Summoner Spell, gain Movement Speed (10% for melee champions / 8% for ranged champions) for 4 seconds. The same ability can only trigger this once every 4 seconds. Tier 3 (unlocks 10:00+, +1000g from Ionian Boots). |
| passiveDescTh | รองเท้าขั้น 3 (ปลดล็อก 10:00+ อัปจาก Ionian Boots +1000g): เร่งคูลดาวน์ Spell +20% และเมื่อโดนสกิล/ฮีล/ให้โล่เพื่อน หรือกด Spell จะวิ่งไว 10% (ใกล้) / 8% (ไกล) นาน 4 วิ | Summoned: ได้ Summoner Spell Haste 20% Noxian Haste: หลังใช้สกิลทำดาเมจแชมเปี้ยน ฮีล/ให้โล่เพื่อน หรือใช้ Summoner Spell ได้ความเร็วเคลื่อนที่ 10% (ระยะใกล้) / 8% (ระยะไกล) นาน 4 วิ สกิลเดิมทำงานซ้ำได้ทุก 4 วิ รองเท้าขั้น 3 (ปลดล็อก 10:00+ อัปจาก Ionian Boots +1000g) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Immortal Treads (`immortal_treads`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Balance + Conversion + Now and Forever | Balance of Power / Conversion / Now and Forever |
| passiveNameTh | Now and Forever (+5% ดาเมจ / +12% ฮีล&โล่) | Balance of Power / Conversion / Now and Forever |
| passiveDescEn | Tier 3 (unlocks 10:00+, +1000g from Gluttonous Greaves): Keeps Adaptive AD/AP & up to 10% Omnivamp. Above 50% HP deal 5% bonus damage; below 50% HP gain +12% Healing & Shielding. | Balance of Power: Gain 12 Attack Damage or 20 Ability Power (Adaptive). Conversion: Gain 5% Omnivamp. Champion takedowns grant an additional 0.5% Omnivamp, up to 5%. Now and Forever: When you have more than 50% Health, deal 5% bonus damage. When below 50% Health, gain 12% increased healing and shielding. Tier 3 (unlocks 10:00+, +1000g from Gluttonous Greaves). |
| passiveDescTh | รองเท้าขั้น 3 (ปลดล็อก 10:00+ อัปจาก Gluttonous Greaves +1000g): คงพลัง AD/AP และดูดเลือดสูงสุด 10% พร้อมพาสซีฟ: เลือดเกิน 50% ตีแรงขึ้น 5% / เลือดต่ำกว่า 50% รับฮีลและโล่แรงขึ้น +12% | Balance of Power: ได้ AD +12 หรือ AP +20 (ปรับตามสาย) Conversion: ได้ Omnivamp 5% มีส่วนร่วมฆ่าแชมเปี้ยนเพิ่มอีกครั้งละ 0.5% สูงสุด +5% Now and Forever: เลือดเกิน 50% ทำดาเมจเพิ่ม 5% เลือดต่ำกว่า 50% ได้รับฮีลและโล่เพิ่ม 12% รองเท้าขั้น 3 (ปลดล็อก 10:00+ อัปจาก Gluttonous Greaves +1000g) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Dagger (`dagger`)

Source: Riot 7.3: Dagger price 500 -> 400, Attack Speed 15% -> 12%

Note: Confirmed by Riot 7.3 (price and stat); no change needed.

### Immortal Shieldbow (`immortal_shieldbow`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +40 AD, +15% Attack Speed, +25% Crit, +5% Vamp | +55 AD, +25% Crit |
| statsSummaryTh | +40 AD, +15% AS, +25% คริ, +5% ดูดเลือด | +55 AD, +25% อัตราคริ |
| passiveNameEn | Lifeline Crit Shield | Lifeline |
| passiveNameTh | โล่ป้องกันเบิร์สเมื่อเลือดต่ำกว่า 35% | Lifeline |
| passiveDescEn | Grants a scaling Lifeline shield and bonus Physical Vamp when dropping below 35% HP. | Taking damage that would put you below 35% Health grants a shield for 3 seconds (380-700 for melee, 320-550 for ranged, based on level). (70s Cooldown) |
| passiveDescTh | กางโล่กันเบิร์สและเพิ่มดูดเลือดเมื่อ HP ต่ำกว่า 35% ช่วยให้แครี่และไฟต์เตอร์คริรอดจากการล้วง | โดนดาเมจจนเลือดต่ำกว่า 35% ได้โล่ 3 วิ ระยะใกล้ 380-700 / ระยะไกล 320-550 (ตามเลเวล) (คูลดาวน์ 70 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Stormrazor (`stormrazor`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +40 AD, +20% AS, +25% Crit | +50 AD, +20% Attack Speed, +25% Crit |
| statsSummaryTh | +40 AD, +20% AS, +25% คริ | +50 AD, +20% ความเร็วโจมตี, +25% อัตราคริ |
| passiveNameEn | Paralyze Energized | Energized / Bolt |
| passiveNameTh | ยิงชาร์จติดสโลว์ + วิ่งไว | Energized / Bolt |
| passiveDescEn | Energized attack deals bonus magic damage, slows enemies by 75% briefly, and boosts your kiting tempo. | Energized: Moving and attacking generate an Energized attack. Bolt: Your Energized attack deals 100 bonus magic damage and grants 35% Movement Speed for 1.5 seconds. |
| passiveDescTh | ชาร์จยิงครบทำให้ศัตรูช้าลงทันทีและช่วยไคท์คุมระยะในเลน | Energized: เคลื่อนที่และโจมตีเพื่อชาร์จการโจมตี Energized Bolt: การโจมตี Energized ทำดาเมจเวทเพิ่ม 100 และได้ความเร็วเคลื่อนที่ 35% นาน 1.5 วิ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Serpent's Fang (`serpents_fang`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +55 AD, +12 Armor Pen, +10 Ability Haste | +50 AD, +10 Ability Haste, +15 Armor Pen |
| statsSummaryTh | +55 AD, +12 เจาะเกราะ, +10 เร่งสกิล | +50 AD, +10 เร่งสกิล, +15 เจาะเกราะ |
| passiveNameTh | Shield Reaver (ตัดโล่สาย AD) | Shield Reaver |
| passiveDescEn | Dealing physical damage cuts enemy shields by 50% (melee) or 35% (ranged)—destroys Lulu, Karma, and Sett shields. | Dealing damage to an enemy champion reduces any shields they gain for 3s. Melee champions apply (10% of bonus AD + 40)% shield reduction, capped at 60%; while ranged champions apply (10% of bonus AD + 25)% shield reduction, capped at 45%. When you damage an enemy who is unaffected by Shield Reaver, all shields on them are reduced by the same values. |
| passiveDescTh | ทำดาเมจกายภาพแล้วลดโล่ป้องกันของศัตรูลง 35%-50% แก้ทาง Lulu, Janna, Karma และ Sett | ทำดาเมจใส่แชมเปี้ยนลดโล่ที่เป้าได้รับ 3 วิ ระยะใกล้ลด (40 + 10% bonus AD)% สูงสุด 60% ระยะไกลลด (25 + 10% bonus AD)% สูงสุด 45% และลดโล่ที่มีอยู่แล้วด้วยค่าเดียวกัน |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Hullbreaker (`hullbreaker`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +50 AD, +400 HP, +4% Move Speed | +50 AD, +400 HP |
| statsSummaryTh | +50 AD, +400 พลังชีวิต, +4% วิ่งไว | +50 AD, +400 เลือด |
| passiveNameEn | Skipper Siege | Set Sail / Skipper / Boarding Party |
| passiveNameTh | Skipper (ดันป้อมและบัฟครีป) | Set Sail / Skipper / Boarding Party |
| passiveDescEn | Every 5th attack deals massive bonus physical damage to structures and empowers nearby siege minions. | Set Sail: Gain 5% Movement Speed. Skipper: Every 4th attack against champions and epic monsters deals bonus physical damage equal to 160% base Attack Damage plus 5% Health (ranged champions deal 40% of the damage), increased to 240% base Attack Damage plus 9% Health against structures (ranged champions deal 40% of the damage). Boarding Party: Nearby allied siege and super minions gain 20-130 Armor (25% bonus if you're a ranged champion) and 10-120 Magic Resistance (based on level) (25% bonus if you're a ranged champion). |
| passiveDescTh | ตีครบทุก 5 ครั้งทุบป้อมแรงมากและเสริมพลังมินเนี่ยนรถถัง เหมาะกับสาย Split-Push | Set Sail: ได้ความเร็วเคลื่อนที่ +5% Skipper: ทุกการโจมตีที่ 4 ใส่แชมเปี้ยนหรือมอนสเตอร์ใหญ่ ทำดาเมจกายภาพเพิ่ม 160% AD พื้นฐาน + 5% เลือด ใส่สิ่งก่อสร้างเพิ่มเป็น 240% AD พื้นฐาน + 9% เลือด (ระยะไกลทำได้ 40%) Boarding Party: มินเนี่ยนปืนใหญ่/ซูเปอร์ฝ่ายเดียวกันใกล้ตัวได้เกราะ 20-130 และต้านเวท 10-120 ตามเลเวล (แชมป์ระยะไกลได้โบนัส 25%) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Horizon Focus (`horizon_focus`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +80 AP, +150 HP, +15 Ability Haste, +7% Magic Pen | +80 AP, +25 Ability Haste |
| statsSummaryTh | +80 AP, +150 HP, +15 เร่งสกิล, +7% เจาะเวท | +80 AP, +25 เร่งสกิล |
| passiveNameEn | Hypershot Reveal | Hypershot / Focus |
| passiveNameTh | Hypershot (สกิลไกลหรือ CC ทำดาเมจแรงขึ้น) | Hypershot / Focus |
| passiveDescEn | Long-range abilities or CC stack Hypershot marks that reveal targets and detonate for bonus magic damage. | Hypershot: Damaging an enemy champion with an ability from 600 units away reveals them for 8 seconds and increases damage dealt to them by 10%. Focus: When Hypershot is triggered, it reveals all enemy champions within 1.200 units of the target for 3s. (12s Cooldown) |
| passiveDescTh | สกิลระยะไกลหรือสกิล CC แปะเครื่องหมายเปิดเผยตัวและระเบิดดาเมจเวทเสริม | Hypershot: ทำดาเมจสกิลใส่แชมเปี้ยนจากระยะ 600 หน่วยขึ้นไป เปิดเผยเป้าหมาย 8 วิ และทำดาเมจใส่เป้าหมายเพิ่ม 10% Focus: เมื่อ Hypershot ทำงาน เปิดเผยแชมเปี้ยนศัตรูทั้งหมดในระยะ 1,200 หน่วยรอบเป้าหมาย 3 วิ (คูลดาวน์ 12 วิ) |
| counterTags | ['MAGIC_PEN'] | [] |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Cosmic Drive (`cosmic_drive`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +75 AP, +30 Ability Haste, +5% Move Speed, +7% Magic Pen | +70 AP, +300 HP, +25 Ability Haste, +4% Move Speed |
| statsSummaryTh | +75 AP, +30 เร่งสกิล, +5% วิ่งไว, +7% เจาะเวท | +70 AP, +300 เลือด, +25 เร่งสกิล, +4% ความเร็วเคลื่อนที่ |
| passiveNameTh | Spelldance (สกิลโดนแล้ววิ่งไว) | Spelldance |
| passiveDescEn | Hitting enemy champions with abilities grants ramping Move Speed and massive Ability Haste for kiting mages. | Dealing magic or true damage to champions grants 30 Movement Speed for 4 seconds. |
| passiveDescTh | สกิลโดนศัตรูแล้ววิ่งไวขึ้นต่อเนื่อง พร้อมเร่งสกิลสูงสุด ช่วยเมจไคท์ในไฟต์ | ทำดาเมจเวทหรือดาเมจจริงใส่แชมเปี้ยน ได้ความเร็วเคลื่อนที่ +30 นาน 4 วิ |
| counterTags | ['MAGIC_PEN', 'ENGAGE_MOBILITY'] | ['ENGAGE_MOBILITY'] |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Malignance (`malignance`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Scorn & Hatefog | Scorn / Hatefog |
| passiveNameTh | เร่งคูลดาวน์อัลติ + บ่อเผาลดต้านเวท | Scorn / Hatefog |
| passiveDescEn | Grants Ultimate Haste and creates a burning zone under enemies hit by your Ultimate that shreds Magic Resist. | Scorn: Your Ultimate abilities gain 20 Ability Haste. Hatefog: Damaging a champion with your Ultimate burns the ground beneath them for 3 seconds, dealing magic damage equal to 60 plus 5% AP per second and reducing their Magic Resist by 10. Burn radius increases with damage, reaching maximum radius at 800 damage. |
| passiveDescTh | ลดคูลดาวน์สกิล 4 และสร้างบ่อไฟเผาลด MR ศัตรูเมื่ออัลติเมตโดน | Scorn: อัลติได้ Ability Haste +20 Hatefog: อัลติโดนแชมเปี้ยนจะเผาพื้นใต้เป้า 3 วิ ทำดาเมจเวท 60 + 5% AP ต่อวินาที และลดต้านเวท 10 รัศมีกว้างขึ้นตามดาเมจ (สูงสุดที่ 800 ดาเมจ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Banshee's Veil (`banshees_veil`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Safeguard / Annul Spell Shield | Annul |
| passiveNameTh | โล่กันสกิล + ลดดาเมจเบิร์ส | Annul |
| passiveDescEn | Grants a spell shield that blocks the next enemy ability and absorbs burst—core Mage anti-AP/assassin defense (replaced Crown in Patch 7.2). | Grants a spell shield that blocks the next hostile ability. (30s Cooldown) |
| passiveDescTh | สร้างโล่กันสกิลบล็อกสกิลศัตรู 1 ครั้งและช่วยรับเบิร์ส เป็นไอเทมกันเมจ/ตัวล้วงหลักแทน Crown ตั้งแต่แพตช์ 7.2 | ได้โล่กันสกิลที่บล็อกสกิลศัตรูครั้งถัดไป (คูลดาวน์ 30 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Redemption (`redemption`)

Source: WrTrueMeta (https://wrtruemeta.com); official in-game name (Riot notes / WrTrueMeta)

| field | old | new |
|---|---|---|
| nameEn | Redemption | Salvation |
| nameTh | Redemption | Salvation |
| statsSummaryEn | +40 AP, +10 AH, +8% Heal/Shield Power (7.3) | +40 AP, +10 Ability Haste, +50% Mana Regen, +8% Heal/Shield Power |
| statsSummaryTh | +40 AP, +10 เร่งสกิล, +8% พลังฮีลและโล่ (7.3) | +40 AP, +10 เร่งสกิล, +50% ฟื้นฟูมานา, +8% พลังฮีลและโล่ |
| passiveNameEn | Salvation | Intervention (Active) |
| passiveNameTh | คลื่นฮีลพันธมิตรเป็นระยะ | Intervention (Active) |
| passiveDescEn | Periodically heals nearby allies over time while boosting Heal & Shield power. | Target a large area. After 2.5s, restore 150-350 Health (based on ally's level) to allied units and deal 10% of max Health as true damage to enemy champions. (60s Cooldown) Can be cast while dead. |
| passiveDescTh | ปล่อยคลื่นฟื้นฟูพลังชีวิตพันธมิตรรอบตัวเป็นระยะ พร้อมเพิ่มความแรงสกิลฮีลและโล่ | กดใช้: เลือกพื้นที่กว้าง หลัง 2.5 วิ ฮีลฝ่ายเดียวกัน 150-350 (ตามเลเวลเพื่อน) และทำดาเมจจริง 10% ของเลือดสูงสุดใส่แชมเปี้ยนศัตรู (คูลดาวน์ 60 วิ) ใช้ได้แม้ตายอยู่ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Dead Man's Plate (`dead_mans_plate`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +300 HP, +50 Armor, +5% Move Speed | +350 HP, +70 Armor |
| statsSummaryTh | +300 พลังชีวิต, +50 เกราะ, +5% วิ่งไว | +350 เลือด, +70 เกราะ |
| passiveNameEn | Shipwrecker Momentum | Momentum / Crushing Blow |
| passiveNameTh | สะสมความเร็ววิ่ง + ทุบติดสโลว์ | Momentum / Crushing Blow |
| passiveDescEn | Builds Momentum move speed while moving; next attack discharges bonus damage and slows the target. | Momentum: Moving builds Momentum, granting up to 40 Move Speed at 100 stacks. Attacking removes all Momentum. Stacks decay when movement is impaired. Crushing Blow: Attacks deal up to 100 bonus magic damage based on Momentum removed. Melee attacks with max Momentum slows by 75% for 1 second. |
| passiveDescTh | เดินแล้วเร็วขึ้นเรื่อยๆ ตีครั้งต่อไปติดโบนัสดาเมจและสโลว์ ช่วยแทงค์และจังเกิ้ลเดินเปิดไฟต์ | Momentum: เคลื่อนที่เพื่อสะสม Momentum ได้ความเร็วเคลื่อนที่สูงสุด +40 ที่ 100 สแตค การโจมตีจะใช้ Momentum ทั้งหมด สแตคลดลงเมื่อโดนขัดการเคลื่อนที่ Crushing Blow: การโจมตีทำดาเมจเวทเพิ่มสูงสุด 100 ตาม Momentum ที่ใช้ แชมป์ระยะใกล้ที่ Momentum เต็มจะสโลว์ 75% นาน 1 วิ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Abyssal Mask (`abyssal_mask`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Unmake Aura | Unmake |
| passiveNameTh | ลดต้านเวทศัตรูรอบตัว | Unmake |
| passiveDescEn | Curses nearby enemy champions, storing magic damage taken and amplifying allied magic burst. | All enemy champions within 6.5 meters take 12% increased magic damage. |
| passiveDescTh | กันเวทสูงพร้อมเก็บประจุระเบิดเวทและช่วยเพิ่มดาเมจเวทให้เพื่อนร่วมทีม | แชมเปี้ยนศัตรูในระยะ 6.5 เมตร รับดาเมจเวทเพิ่ม 12% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Winter's Approach (`winters_approach`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +350 HP, +500 Mana, +15 Ability Haste | +500 HP, +15 Ability Haste, +500 Mana |
| statsSummaryTh | +350 HP, +500 มานา, +15 เร่งสกิล | +500 เลือด, +15 เร่งสกิล, +500 มานา |
| passiveNameEn | Fimbulwinter Shield | Awe / Mana Charge |
| passiveNameTh | แปลงเป็น Fimbulwinter กางโล่เมื่อทำ CC | Awe / Mana Charge |
| passiveDescEn | Stacks Tear of the Goddess into Fimbulwinter, granting a shield whenever you immobilize or slow enemies. | Awe: Grants bonus Health equal to 15% of max Mana and refunds 15% of all Mana spent. Mana Charge: Attacks, Mana expenditure and damage taken from champions, structures and epic monsters grant 14 max Mana, up to 700, at which point Winter's Approach transforms into Fimbulwinter. Triggers up to 3 times every 10 seconds. You may only carry one Tear of the Goddess item at a time. |
| passiveDescTh | สะสมมานาจนเปลี่ยนเป็น Fimbulwinter ได้โล่ทันทีทุกครั้งที่สตั๊นหรือสโลว์ศัตรู | Awe: ได้เลือดโบนัส 15% ของมานาสูงสุด และคืนมานา 15% ของที่ใช้ Mana Charge: โจมตี ใช้มานา และรับดาเมจจากแชมเปี้ยน/ป้อม/มอนสเตอร์ใหญ่ ทำให้มานาสูงสุด +14 สูงสุด 700 แล้วเปลี่ยนเป็น Fimbulwinter (ทำงานได้ 3 ครั้งต่อ 10 วิ) ถือไอเทมสาย Tear ได้ชิ้นเดียว |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Mantle of the Twelfth Hour (`mantle_of_twelfth_hour`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +200 HP, +45 Armor, +45 MR | +600 HP, +20 Ability Haste |
| statsSummaryTh | +200 เลือด, +45 เกราะ, +45 ต้านเวท | +600 เลือด, +20 เร่งสกิล |
| passiveNameEn | Lifeline Resurgence | Lifeline |
| passiveNameTh | ฮีลฟื้นเลือด + วิ่งไวเมื่อใกล้ตาย | Lifeline |
| passiveDescEn | Wild Rift exclusive: dropping below 35% HP heals rapidly, boosts Slow Resist, and grants Move Speed. | Dropping below 30% max Health grants 200-300 bonus Health for 5 seconds and heals you over those 5 seconds for 200-400 + 120% bonus Armor + 120% bonus Magic Resist + 15% bonus Health. During it, gain 10% size, 10% Movement Speed and 20% Tenacity. |
| passiveDescTh | ไอเทมเฉพาะ Wild Rift: เมื่อ HP ต่ำกว่า 35% จะฮีลตัวเองและต้านสโลว์+วิ่งไวทันที | เลือดต่ำกว่า 30% ได้เลือดโบนัส 200-300 นาน 5 วิ และฟื้นเลือด 200-400 + 120% เกราะโบนัส + 120% ต้านเวทโบนัส + 15% เลือดโบนัส ใน 5 วิ ระหว่างนั้นตัวใหญ่ขึ้น 10% วิ่งเร็วขึ้น 10% และได้ Tenacity 20% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Dawnshroud (`dawnshroud`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +250 HP, +45 Armor, +45 MR | +250 HP, +50 Armor, +30 Magic Resist |
| statsSummaryTh | +250 เลือด, +45 เกราะ, +45 ต้านเวท | +250 เลือด, +50 เกราะ, +30 ต้านเวท |
| passiveNameEn | Dawnbringer Reveal | Dawnbringer |
| passiveNameTh | เปิดไฟต์ด้วย CC แล้วระเบิดเวท+เปิดแมพ | Dawnbringer |
| passiveDescEn | Wild Rift exclusive: immobilizing a champion deals AoE magic damage and reveals nearby stealthed enemies & wards. | When you immobilize a champion champion or are immobilized within 400 units of an enemy champion, reveal all nearby enemy champions for 3 seconds, deal magic damage equal to 40 + 2.5% bonus Health and gain 20% Armor and Magic Resistance (3s Cooldown) |
| passiveDescTh | ไอเทมเฉพาะ Wild Rift: เมื่อหยุดศัตรูด้วย CC จะระเบิดดาเมจเวทและส่องเปิดเผยตัวล่องหนกับวอร์ด | เมื่อติด CC แชมเปี้ยน หรือโดน CC ในระยะ 400 หน่วยจากแชมเปี้ยนศัตรู จะเปิดเผยแชมเปี้ยนศัตรูใกล้เคียง 3 วิ ทำดาเมจเวท 40 + 2.5% เลือดโบนัส และได้เกราะ/ต้านเวท +20% (คูลดาวน์ 3 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Yun Tal Wildarrows (`yun_tal_wildarrows`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Practice Makes Lethal / Flurry | Practice Makes Perfect / Flurry |
| passiveNameTh | สะสมคริติคอลและเร่งตีไว | Practice Makes Perfect / Flurry |
| passiveDescEn | Basic attacks permanently stack Crit Chance up to 25%; triggering Flurry grants massive bonus Attack Speed against champions. | Practice Makes Perfect: Attacks permanently grant Critical Rate, 0.4% per attack for melee and 0.2% for ranged, up to 25%. Flurry: Attacking an enemy champion grants 35% Attack Speed for 6 seconds. (25s Cooldown, reduced by 1s per attack and 2s on a Critical Strike) |
| passiveDescTh | โจมตีปกติสะสมโอกาสคริจนครบ 25% พร้อมบัฟความเร็วโจมตีพุ่งสูงเมื่อเปิดไฟต์ใส่แชมเปี้ยน | Practice Makes Perfect: การโจมตีเพิ่มโอกาสคริถาวร 0.4% (ระยะใกล้) / 0.2% (ระยะไกล) ต่อครั้ง สูงสุด 25% Flurry: โจมตีแชมเปี้ยนศัตรูได้ความเร็วโจมตี +35% นาน 6 วิ (คูลดาวน์ 25 วิ ลดลง 1 วิต่อการโจมตี และ 2 วิเมื่อคริ) |
| counterTags | ['ARMOR_PEN'] | [] |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Hexoptics C44 (`hexoptics_c44`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Eagle Eye / Zoom | Magnification / Arcane Aim |
| passiveNameTh | ยิ่งไกลยิ่งแรง + เพิ่มระยะหลังคิล | Magnification / Arcane Aim |
| passiveDescEn | Deals up to 10% bonus damage based on distance from target and grants +100 attack range after scoring a takedown. | Magnification: Attacks deal 0-10% bonus damage based on how far the enemy is, reaching the maximum at 550 units. Arcane Aim: When a champion you damaged within the last 3 seconds dies, gain 100 bonus Attack Range for 8 seconds. |
| passiveDescTh | ยิ่งยิงจากระยะไกลยิ่งทำดาเมจแรงขึ้นสูงสุด 10% และเพิ่มระยะโจมตี +100 หน่วยเมื่อมีส่วนร่วมสังหาร | Magnification: การโจมตีทำดาเมจเพิ่ม 0-10% ตามระยะห่างจากเป้า สูงสุดที่ 550 หน่วย Arcane Aim: ถ้าแชมเปี้ยนที่ทำดาเมจใส่ภายใน 3 วิตาย ได้ระยะโจมตี +100 นาน 8 วิ |
| counterTags | ['ARMOR_PEN'] | [] |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Rapid Firecannon (`rapid_firecannon`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Sharpshooter (Energized) | Energized / Sharpshooter |
| passiveNameTh | ชาร์จยิงระยะไกล | Energized / Sharpshooter |
| passiveDescEn | Energized attacks gain +35% bonus attack range (up to +150) and deal bonus magic damage for safe poke. | Energized: Moving and attacking generate an Energized attack. Sharpshooter: Your Energized attack deals 80 bonus magic damage and grants 35% bonus Attack Range, up to 150. |
| passiveDescTh | เมื่อชาร์จเต็ม การโจมตีถัดไปจะมีระยะไกลขึ้น +35% และสร้างโบนัสดาเมจเวทเหมาะสำหรับตอดระยะไกล | Energized: เคลื่อนที่และโจมตีเพื่อชาร์จการโจมตี Energized Sharpshooter: การโจมตี Energized ทำดาเมจเวทเพิ่ม 80 และได้ระยะโจมตี +35% (สูงสุด +150) |
| counterTags | ['ARMOR_PEN'] | [] |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Statikk Shiv (`statikk_shiv`)

Source: WrTrueMeta (https://wrtruemeta.com); WrTrueMeta text; bounce count 3/4/5/6 per Riot 7.3 notes (WrTrueMeta listed 4-7)

| field | old | new |
|---|---|---|
| passiveNameEn | Electrospark (Energized) | Energized / Electrospark / ElectroShock |
| passiveNameTh | สายฟ้าชิ่งเคลียร์เวฟและทีมไฟต์ | Energized / Electrospark / ElectroShock |
| passiveDescEn | Energized attacks unleash Electrospark chain lightning to 3–6 targets dealing bonus magic damage and applying on-hit effects to secondary targets (no Crit). | Energized: Moving and attacking generate an Energized attack. Electrospark: Your Energized attack fires chain lightning that bounces to 3/4/5/6 targets (levels 1/5/9/13), dealing 60 magic damage, or 90 against minions and monsters. On-hit effects apply to the bounce targets. ElectroShock: Attacks grant 7 bonus Energized stacks. |
| passiveDescTh | การโจมตีแบบชาร์จปล่อยสายฟ้า Electrospark ชิ่งใส่ศัตรู 3–6 เป้าหมาย ทำดาเมจเวทเสริมและติดเอฟเฟกต์ On-hit กับเป้าหมายรอง (ไม่มีคริ) | Energized: เคลื่อนที่และโจมตีเพื่อชาร์จการโจมตี Energized Electrospark: การโจมตี Energized ปล่อยสายฟ้ากระโดดไปยังเป้า 3/4/5/6 ตัว (เลเวล 1/5/9/13) ทำดาเมจเวท 60 (90 ต่อมินเนี่ยนและมอนสเตอร์) และติดเอฟเฟกต์ On-hit กับเป้ารอง ElectroShock: การโจมตีปกติให้สแตค Energized เพิ่ม 7 |
| counterTags | ['MAGIC_PEN', 'ENGAGE_MOBILITY'] | ['ENGAGE_MOBILITY'] |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Fiendhunter Bolts (`fiendhunter_bolts`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Nightvigil / Opening Volley | Night Vigil / Opening Barrage |
| passiveNameTh | เร่งอัลติ + เบิร์สหลังเปิดอัลติ | Night Vigil / Opening Barrage |
| passiveDescEn | Grants +20 Ultimate Haste; after casting Ultimate, your next 3 attacks gain massive Attack Speed and guaranteed critical strikes. | Night Vigil: Gain 20 ultimate Ability Haste. Opening Barrage: After casting your ultimate, your next 3 attacks within 8 seconds gain 50% Attack Speed and are guaranteed to Critically Strike for 85% of your normal Critical Strike damage. An attack that would already Critically Strike deals 17.5% bonus true damage instead. (45s Cooldown) |
| passiveDescTh | เพิ่มความเร็วคูลดาวน์อัลติ 20 หน่วย และหลังกดอัลติ 3 นัดถัดไปจะตีไวขึ้นมากพร้อมการันตีคริ | Night Vigil: ได้ Ability Haste ของอัลติ +20 Opening Barrage: หลังใช้อัลติ การโจมตี 3 ครั้งถัดไปภายใน 8 วิ ได้ความเร็วโจมตี +50% และคริแน่นอน (85% ของดาเมจคริปกติ) ถ้าการโจมตีนั้นคริอยู่แล้วจะทำดาเมจจริงเพิ่ม 17.5% แทน (คูลดาวน์ 45 วิ) |
| counterTags | ['ARMOR_PEN'] | [] |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Guinsoo's Rageblade (`guinsoos_rageblade`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameTh | สะสมตีไว + เบิ้ลเอฟเฟกต์ On-Hit | Wrath / Seething Strike |
| passiveDescEn | Attacks grant stacking Attack Speed; at max stacks every 3rd attack triggers On-Hit effects twice to shred tanks. | Wrath: Attacks deal 30 bonus magic damage on hit. Seething Strike: Attacks grant 8% Attack Speed, stacking up to 4 times. At max stacks, every 3rd attack triggers an additional on-hit effect. |
| passiveDescTh | โจมตีสะสมความเร็วโจมตีต่อเนื่อง และทุกนัดที่ 3 จะติดเอฟเฟกต์ On-Hit ซ้ำ 2 ครั้งละลายแทงค์ไวมาก | Wrath: การโจมตีทำดาเมจเวทเพิ่ม 30 Seething Strike: การโจมตีให้ความเร็วโจมตี +8% ซ้อนได้ 4 ครั้ง เมื่อเต็ม ทุกการโจมตีที่ 3 ติดเอฟเฟกต์ On-hit เพิ่มอีก 1 ครั้ง |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Kaenic Rookern (`kaenic_rookern`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameTh | สร้างโล่กันเวทอัตโนมัติ | Magebane |
| passiveDescEn | After avoiding damage from champions for 12s, gain a Magic Shield equal to 50–150 + 14% max HP. | After not taking magic damage for 12 seconds, gain a magic shield that absorbs damage equal to 50-150 + 14% of max Health. |
| passiveDescTh | เมื่อไม่โดนดาเมจจากแชมเปี้ยน 12 วิ จะได้โล่กันเวทขนาดใหญ่ (50–150 + 14% เลือดสูงสุด) กันโป๊กและเบิร์สเวท | ถ้าไม่โดนดาเมจเวท 12 วิ ได้โล่กันเวท 50-150 + 14% เลือดสูงสุด |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Echoes of Helia (`echoes_of_helia`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameTh | ทำดาเมจเก็บชาร์จฮีล+ยิงเวท | Soul Siphon |
| passiveDescEn | Damaging enemies grants Soul Shards; healing or shielding an ally consumes shards to heal them and blast the nearest enemy. | 30% of pre-mitigation damage dealt to enemy champions is stored as Soul Fragments, up to 80-250 based on level. Healing or shielding an allied champion other than yourself consumes every fragment to heal them for the same amount. |
| passiveDescTh | โจมตีศัตรูเก็บชาร์จ เมื่อฮีลหรือใส่โล่ให้เพื่อนจะใช้ชาร์จช่วยฮีลเพิ่มพร้อมยิงดาเมจเวทใส่ศัตรูใกล้สุด | เก็บ 30% ของดาเมจ (ก่อนหักเกราะ) ที่ทำใส่แชมเปี้ยนเป็น Soul Fragments สูงสุด 80-250 ตามเลเวล เมื่อฮีลหรือให้โล่เพื่อน (ไม่รวมตัวเอง) จะใช้ทั้งหมดฮีลเพื่อนเท่ากับจำนวนนั้น |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Diadem of Songs (`diadem_of_songs`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Harmony / Consonance | Harmony / Diadem |
| passiveNameTh | ยิ่งมานาเยอะยิ่งฮีลต่อเนื่อง | Harmony / Diadem |
| passiveDescEn | Stacks bonus Max Mana over time and triggers pulsing heals for the lowest-HP nearby ally when casting heals or shields. | Harmony: Gain bonus Heal and Shield Power equal to 0.25% of max Mana and refund 25% of Mana spent. Diadem: While you, or an ally you healed or shielded in the last 3 seconds, are in combat, heal the nearby allied champion with the lowest Health within 800 units each second for 0.8% of your max Mana. |
| passiveDescTh | สะสมมานาสูงสุดเพิ่มพลังฮีล/โล่ และปล่อยคลื่นฮีลใส่เพื่อนที่เลือดน้อยสุดรอบตัวเมื่อใช้สกิลซัพพอร์ต | Harmony: ได้พลังฮีลและโล่เท่ากับ 0.25% ของมานาสูงสุด และคืนมานา 25% ของที่ใช้ Diadem: ขณะตัวเองหรือเพื่อนที่เพิ่งฮีล/ให้โล่ภายใน 3 วิอยู่ในการต่อสู้ ทุกวินาทีจะฮีลเพื่อนที่เลือดต่ำสุดในระยะ 800 หน่วย 0.8% ของมานาสูงสุด |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Yordle Trap (`yordle_trap`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameTh | ลดต้านทานศัตรู + แจกความเร็วทีม | Catcher |
| passiveDescEn | Immobilizing or disrupting enemies marks them and boosts nearby allies' Attack Speed and Move Speed in skirmishes. | Slowing or immobilizing an enemy champion empowers you for 8 seconds (4 for ranged), granting 20 Movement Speed. While empowered, you and nearby allies gain 30% bonus Attack Speed (20% for ranged). A kill by you or an empowered ally grants you 20 gold. |
| passiveDescTh | เมื่อล็อกหรือขัดขวางศัตรู จะทำเครื่องหมายและเพิ่มความเร็วโจมตี+วิ่งไวให้เพื่อนร่วมทีมรอบข้าง | สโลว์หรือหยุดการเคลื่อนที่แชมเปี้ยนศัตรูจะเสริมพลัง 8 วิ (ระยะไกล 4 วิ) ได้ความเร็วเคลื่อนที่ +20 ตัวเองและเพื่อนใกล้ ๆ ได้ความเร็วโจมตี +30% (ระยะไกล 20%) ถ้าใครที่ได้บัฟฆ่าได้ คุณได้ 20 ทอง |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Mikael's Blessing (`mikaels_blessing`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Active: Purify | Purify (Active) |
| passiveNameTh | กดใช้: ล้าง CC และฮีลให้เพื่อนร่วมทีม | Purify (Active) |
| passiveDescEn | Active (60s CD): Cleanses all Crowd Control from an allied champion and restores their Health. | Remove all crowd control debuffs (excluding knock up and suppression) from an allied champion, grant them crowd control immunity for 0.2s, and heal them for 150–250 Health. (75s Cooldown) |
| passiveDescTh | กดใช้ (CD 60 วิ): ล้างสถานะควบคุม (สตั๊น/ใบ้/ล็อก) ให้แชมเปี้ยนฝั่งเดียวกันพร้อมฮีลทันที | กดใช้: ล้าง CC ทั้งหมด (ยกเว้นกระแทกลอยและ Suppression) ให้เพื่อน 1 คน กัน CC 0.2 วิ และฮีล 150-250 (คูลดาวน์ 75 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Stridebreaker (`stridebreaker`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +40 AD, +400 HP, +25% AS, +15 AH • Active Slot | +40 AD, +400 HP, +25% Attack Speed • Active Slot |
| statsSummaryTh | +40 AD, +400 เลือด, +25% ตีไว, +15 เร่งสกิล • ช่อง Active | +40 AD, +400 เลือด, +25% ความเร็วโจมตี • ช่อง Active |
| passiveNameEn | Active: Breaking Shockwave | Breaking Shockwave (Active) / Stride (Passive) |
| passiveNameTh | กดใช้: ฟันรอบตัวสโลว์ศัตรู + พุ่งไว | Breaking Shockwave (Active) / Stride (Passive) |
| passiveDescEn | Active (15s CD): Deals AoE physical damage around you, slows enemies by 35%, and grants burst Move Speed per champion hit. | Breaking Shockwave (Active): Activate to dash a short distance, dealing 100% AD as Physical Damage to nearby enemies and slowing them by 40% for 3s (25s cooldown) Stride (Passive): Gain 20 Movement Speed for 2 seconds when you deal physical damage. |
| passiveDescTh | กดใช้ (CD 15 วิ): ฟันคลื่นรอบตัวสร้างดาเมจกายภาพ สโลว์ศัตรู 35% และเร่งความเร็ววิ่งตามจำนวนศัตรูที่โดน | Breaking Shockwave (Active): กดใช้: พุ่งระยะสั้น ทำดาเมจกายภาพ 100% AD ใส่ศัตรูรอบตัว และสโลว์ 40% นาน 3 วิ (คูลดาวน์ 25 วิ) Stride (Passive): ทำดาเมจกายภาพแล้วได้ความเร็วเคลื่อนที่ +20 นาน 2 วิ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Goredrinker (`goredrinker`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Active: Thirsting Slash | Thirsting Slash (Active) |
| passiveNameTh | กดใช้: ฟันดูดเลือดกลับกลางวงไฟต์ | Thirsting Slash (Active) |
| passiveDescEn | Active (15s CD): Slashes nearby enemies for physical damage and heals yourself based on AD plus missing HP for each champion hit. | Deal physical damage equal to 175% Attack Damage to nearby enemies. Restore Health equal to 20% Attack Damage + 10% missing Health for each enemy champion hit. (12s cooldown) |
| passiveDescTh | กดใช้ (CD 15 วิ): ฟันรอบตัวและฮีลตัวเองคืนอย่างมหาศาลตามจำนวนแชมเปี้ยนศัตรูที่โดนในระยะประชิด | กดใช้: ฟันรอบตัว ทำดาเมจกายภาพ 175% AD และฟื้นเลือด 20% AD + 10% เลือดที่หายไป ต่อแชมเปี้ยนศัตรูที่โดน (คูลดาวน์ 12 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Galeforce (`galeforce`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryEn | +50 AD, +15% AS, +25% Crit, +5% Move Speed • Active Slot | +60 AD, +25% Crit, +4% Move Speed • Active Slot |
| statsSummaryTh | +50 AD, +15% ตีไว, +25% คริ, +5% วิ่งไว • ช่อง Active | +60 AD, +25% อัตราคริ, +4% ความเร็วเคลื่อนที่ • ช่อง Active |
| passiveNameEn | Active: Cloudburst | Cloudburst (Active) |
| passiveNameTh | กดใช้: พุ่งหลบสกิลพร้อมยิงมิสไซล์ปิดคิล | Cloudburst (Active) |
| passiveDescEn | Active (60s CD): Dashes in a target direction and fires 3 homing missiles at the lowest-HP nearby enemy for execute damage. | Dash in a target direction and fire 3 missiles at the lowest Health enemy near your destination, prioritizing champions. Deal physical damage equal to 40-125 (based on level) plus 35% bonus Attack Damage. (60s cooldown) |
| passiveDescTh | กดใช้ (CD 60 วิ): พุ่งเคลื่อนที่เพื่อหนีหรือไล่ล่า พร้อมยิงมิสไซล์ติดตามใส่ศัตรูเลือดน้อยสุด | กดใช้: พุ่งไปทิศที่เลือก แล้วยิงกระสุน 3 ลูกใส่ศัตรูที่เลือดต่ำสุดใกล้จุดหมาย (เน้นแชมเปี้ยน) ทำดาเมจกายภาพ 40-125 (ตามเลเวล) + 35% bonus AD (คูลดาวน์ 60 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Blackfire Torch (`blackfire_torch`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Baleful Blaze | Baleful Blaze / Blackfire |
| passiveNameTh | Baleful Blaze | Baleful Blaze / Blackfire |
| passiveDescEn | Dealing damage with abilities causes enemies to burn for 20 + 2% magic damage per second for 3 seconds. Deal 40 plus 2% magic damage every second to monsters. | Baleful Blaze: Dealing damage with abilities causes enemies to burn for 20 + 2% Ability Power magic damage per second for 3 seconds. Deal 40 plus 2% Ability Power magic damage every second to monsters. Blackfire: For each enemy champion or monster affected by your Baleful Blaze, gain 4% Ability Power. |
| passiveDescTh | Dealing damage with abilities causes enemies to burn for 20 + 2% magic damage per second for 3 seconds. Deal 40 plus 2% magic damage every second to monsters. | Baleful Blaze: สกิลที่ทำดาเมจเผาศัตรู 20 + 2% AP ดาเมจเวทต่อวินาที นาน 3 วิ ต่อมอนสเตอร์เป็น 40 + 2% AP ต่อวินาที Blackfire: ได้ AP +4% ต่อศัตรูหรือมอนสเตอร์แต่ละตัวที่ติด Baleful Blaze |

### Bloodletter's Curse (`bloodletters_curse`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveDescTh | Dealing magic damage with abilities or passives to champions reduces their Magic Resist by 7.5% for 6 seconds (max 30%). | ทำดาเมจเวทด้วยสกิลหรือพาสซีฟใส่แชมเปี้ยน ลดต้านเวทเป้าหมาย 7.5% นาน 6 วิ (สูงสุด 30%) |

### Cryptbloom (`cryptbloom`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryTh | +75 AP, +30% Magic Pen, +20 เร่งสกิล | +75 AP, +20 เร่งสกิล, +30% เจาะเวท |
| passiveDescEn | When a champion that you damaged within 3s dies, a nova spreads from their corpse that restores 100 plus 20% Health to allies. (60s Cooldown) | When a champion that you damaged within 3s dies, a nova spreads from their corpse that restores 100 plus 20% Ability Power Health to allies. (60s Cooldown) |
| passiveDescTh | When a champion that you damaged within 3s dies, a nova spreads from their corpse that restores 100 plus 20% Health to allies. (60s Cooldown) | ถ้าแชมเปี้ยนที่ทำดาเมจใส่ภายใน 3 วิตาย จะปล่อยคลื่นจากศพ ฮีลเพื่อน 100 + 20% AP (คูลดาวน์ 60 วิ) |

### Dusk and Dawn (`dusk_and_dawn`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveDescEn | After using an ability, your next attack deals (75% base + 10% ) bonus magic damage and heals you for 10% + 3% bonus Health . After a brief delay, apply on-hits to the target 1 additional time. (1.5s Cooldown) Deals reduced damage to structures. | After using an ability, your next attack deals (75% base + 10% Ability Power) bonus magic damage and heals you for 10% + 3% bonus Health. After a brief delay, apply on-hits to the target 1 additional time. (1.5s Cooldown) Deals reduced damage to structures. |
| passiveDescTh | After using an ability, your next attack deals (75% base + 10% ) bonus magic damage and heals you for 10% + 3% bonus Health . After a brief delay, apply on-hits to the target 1 additional time. (1.5s Cooldown) Deals reduced damage to structures. | หลังใช้สกิล การโจมตีครั้งถัดไปทำดาเมจเวทเพิ่ม 75% AD พื้นฐาน + 10% AP และฮีล 10% AP + 3% เลือดโบนัส จากนั้นติดเอฟเฟกต์ On-hit อีก 1 ครั้ง (คูลดาวน์ 1.5 วิ) ดาเมจใส่สิ่งก่อสร้างลดลง |

### Experimental Hexplate (`experimental_hexplate`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Hexcharged | Hexcharged / Overdrive |
| passiveNameTh | Hexcharged | Hexcharged / Overdrive |
| passiveDescEn | Gain +20 Ability Haste for your ultimate ability. | Hexcharged: Ability Haste Gain +20 Ability Haste for your ultimate ability. Overdrive: After using your ultimate ability, gain 40% Attack Speed and 20% Movement Speed for 8s. (30s Cooldown) |
| passiveDescTh | Gain +20 Ability Haste for your ultimate ability. | Hexcharged: ได้ Ability Haste ของอัลติ +20 Overdrive: หลังใช้อัลติ ได้ความเร็วโจมตี +40% และความเร็วเคลื่อนที่ +20% นาน 8 วิ (คูลดาวน์ 30 วิ) |

### Hollow Radiance (`hollow_radiance`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Immolate | Immolate / Desolate |
| passiveNameTh | Immolate | Immolate / Desolate |
| passiveDescEn | While in combat, deal magic damage equal to 20–30 plus 1% of bonus per second for 5 seconds to nearby enemies. Deals 125% damage against monsters and 200% damage against minions. | Immolate: While in combat, deal magic damage equal to 20–30 plus 1% of bonus Health per second for 5 seconds to nearby enemies. Deals 125% damage against monsters and 200% damage against minions. Desolate: Killing a neutral monster or an enemy deals magic damage equal to 30 plus 2% of bonus Health in an area around them. |
| passiveDescTh | While in combat, deal magic damage equal to 20–30 plus 1% of bonus per second for 5 seconds to nearby enemies. Deals 125% damage against monsters and 200% damage against minions. | Immolate: ขณะต่อสู้ ทำดาเมจเวท 20-30 + 1% เลือดโบนัส ต่อวินาทีใส่ศัตรูรอบตัว นาน 5 วิ แรงขึ้น 125% ต่อมอนสเตอร์ และ 200% ต่อมินเนี่ยน Desolate: ฆ่ามอนสเตอร์หรือศัตรูจะระเบิดรอบตัวเป้า ทำดาเมจเวท 30 + 2% เลือดโบนัส |
| counterTags | [] | ['ANTI_AP_BURST'] |

### Knight's Vow (`knights_vow`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Pledge | Pledge / Sacrifice |
| passiveNameTh | Pledge | Pledge / Sacrifice |
| passiveDescEn | When you buy this item, designate an allied champion as Worthy. You can designate a different ally by selling and repurchasing the item. | Pledge: When you buy this item, designate an allied champion as Worthy. You can designate a different ally by selling and repurchasing the item. Sacrifice: While your Worthy ally is nearby, 10% of the damage they take is redirected to you, and you heal for 10% of the damage they deal to champions. |
| passiveDescTh | When you buy this item, designate an allied champion as Worthy. You can designate a different ally by selling and repurchasing the item. | Pledge: เมื่อซื้อ ให้เลือกเพื่อน 1 คนเป็น Worthy (ขายแล้วซื้อใหม่เพื่อเปลี่ยนคน) Sacrifice: ขณะ Worthy อยู่ใกล้ รับดาเมจแทนเพื่อน 10% และฮีลตัวเอง 10% ของดาเมจที่เพื่อนทำใส่แชมเปี้ยน |

### Kraken Slayer (`kraken_slayer`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Cloud Stride | Bring It Down |
| passiveNameTh | Cloud Stride | Bring It Down |
| passiveDescEn | +4% Move Speed. | Every third attack deals 150-210 bonus physical damage (120-168 for ranged champions), increased by 0.75% per 1% Health the target is missing, up to 75%. |
| passiveDescTh | +4% Move Speed. | ทุกการโจมตีที่ 3 ทำดาเมจกายภาพเพิ่ม 150-210 (ระยะไกล 120-168) แรงขึ้น 0.75% ต่อเลือดที่หายไป 1% ของเป้า สูงสุด 75% |

### Lord Dominik's Regards (`lord_dominiks_regards`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveDescEn | Deal bonus damage based on the target’s bonus Health. At 1500 bonus Health, the bonus damage is increased up to 15%. | Deal bonus damage based on the target’s bonus Health. At 1200 bonus Health, the bonus damage is increased up to 12%. |
| passiveDescTh | Deal bonus damage based on the target’s bonus Health. At 1500 bonus Health, the bonus damage is increased up to 15%. | ทำดาเมจเพิ่มตามเลือดโบนัสของเป้า สูงสุด +12% เมื่อเป้ามีเลือดโบนัส 1,200 |

### Mercurial Scimitar (`mercurial_scimitar`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveNameEn | Quicksilver Sash (Active) | Quicksilver Sash (Active) / Perseverance (Passive) |
| passiveNameTh | Quicksilver Sash (Active) | Quicksilver Sash (Active) / Perseverance (Passive) |
| passiveDescEn | Removes all crowd control debuffs from you and grants immunity to crowd control for 0.25s. | Quicksilver Sash (Active): Removes all crowd control debuffs from you and grants immunity to crowd control for 0.25s. Perseverance (Passive): When the Quicksilver effects ends, grant 30% Tenacity and 30% Slow Resist for 1.5 seconds. (60s Cooldown) Cannot be used during knock up or knock back effects. |
| passiveDescTh | Removes all crowd control debuffs from you and grants immunity to crowd control for 0.25s. | Quicksilver Sash (Active): กดใช้: ล้าง CC ทั้งหมด และกัน CC 0.25 วิ Perseverance (Passive): เมื่อ Quicksilver หมดผล ได้ Tenacity 30% และต้านสโลว์ 30% นาน 1.5 วิ (คูลดาวน์ 60 วิ) ใช้ไม่ได้ระหว่างโดนกระแทกลอย/ผลักกระเด็น |
| counterTags | ['ANTI_CC_QSS', 'TENACITY'] | ['ANTI_CC_QSS', 'TENACITY', 'ANTI_AP_BURST'] |

### Overlord's Bloodmail (`overlords_bloodmail`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| statsSummaryTh | +450 HP, +30 AD | +30 AD, +450 เลือด |
| passiveNameEn | Tyranny | Tyranny / Retribution |
| passiveNameTh | Tyranny | Tyranny / Retribution |
| passiveDescEn | Gain Attack Damage equal to 2.5% of your bonus Health. | Tyranny: Gain Attack Damage equal to 2.5% of your bonus Health. Retribution: Gain up to 9% increased Attack Damage based on your missing Health. Maximum Retribution bonus while below 30% Health. |
| passiveDescTh | Gain Attack Damage equal to 2.5% of your bonus Health. | Tyranny: ได้ AD เท่ากับ 2.5% ของเลือดโบนัส Retribution: ได้ AD เพิ่มสูงสุด 9% ตามเลือดที่หายไป ได้เต็มเมื่อเลือดต่ำกว่า 30% |

### Radiant Virtue (`radiant_virtue`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveDescEn | Upon casting your ultimate ability, you Transcend, increasing your max Health by 10% for 6s. While Transcended, allied champions within 1,200 units of you heal for 2.5% of your max Health per second over the duration. (60s cooldown) If you're a ranged champion, heals granted are reduced by 50%. | Upon casting your ultimate ability, you Transcend, increasing your max Health by 10% for 6s. While Transcended, allied champions within 1,200 units of you heal for 2% of your max Health per second over the duration. (60s cooldown) If you're a ranged champion, heals granted are reduced by 50%. |
| passiveDescTh | Upon casting your ultimate ability, you Transcend, increasing your max Health by 10% for 6s. While Transcended, allied champions within 1,200 units of you heal for 2.5% of your max Health per second over the duration. (60s cooldown) If you're a ranged champion, heals granted are reduced by 50%. | ใช้อัลติแล้วเข้าสถานะ Transcend เลือดสูงสุด +10% นาน 6 วิ ระหว่างนั้นเพื่อนในระยะ 1,200 หน่วยฟื้นเลือด 2% ของเลือดสูงสุดของคุณต่อวินาที (คูลดาวน์ 60 วิ) แชมป์ระยะไกลฮีลได้ครึ่งเดียว |

### Seeker's Armguard (`seekers_armguard`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveDescTh | Become invulnerable and untargetable for 2.5 seconds, but unable to move, attack, cast abilities or use items. (150s Cooldown) | กดใช้: เป็นอมตะและเลือกเป้าไม่ได้ 2.5 วิ แต่ขยับ โจมตี ใช้สกิล หรือใช้ไอเทมไม่ได้ (คูลดาวน์ 150 วิ) |

### Stormsurge (`stormsurge`)

Source: WrTrueMeta (https://wrtruemeta.com); Riot 7.3i: Price 2800 -> 2900

| field | old | new |
|---|---|---|
| cost | 2800 | 2900 |
| statsSummaryTh | +90 AP, +15 Magic Pen, +6% ความเร็วเคลื่อนที่ | +90 AP, +6% ความเร็วเคลื่อนที่, +15 เจาะเวท |
| passiveNameEn | Stormraider | Stormraider / Squall |
| passiveNameTh | Stormraider | Stormraider / Squall |
| passiveDescEn | When damaging a champion, dealing damage equal to 25% of their max Health within 2.5 seconds applies Squall to them and grants you 25% bonus Movement Speed for 2.5s. (25s Cooldown) | Stormraider: When damaging a champion, dealing damage equal to 25% of their max Health within 2.5 seconds applies Squall to them and grants you 25% bonus Movement Speed for 2.5s. (25s Cooldown) Squall: After 2 seconds, strike the target, dealing magic damage equal to 125 plus 10% Ability Power. If the target is killed before the strike, it detonates immediately in a large area and grants 25 gold. |
| passiveDescTh | When damaging a champion, dealing damage equal to 25% of their max Health within 2.5 seconds applies Squall to them and grants you 25% bonus Movement Speed for 2.5s. (25s Cooldown) | Stormraider: ทำดาเมจรวม 25% ของเลือดสูงสุดแชมเปี้ยนภายใน 2.5 วิ จะติด Squall และได้ความเร็วเคลื่อนที่ +25% นาน 2.5 วิ (คูลดาวน์ 25 วิ) Squall: หลัง 2 วิ ฟาดเป้าหมายด้วยดาเมจเวท 125 + 10% AP ถ้าเป้าตายก่อนจะระเบิดทันทีเป็นวงกว้างและได้ 25 ทอง |

### Unending Despair (`unending_despair`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| passiveDescTh | Every 4 seconds while in combat with a champion, deal 3% of your max Health as magic damage to nearby champions and heal for 250% of the damage dealt. Anguish is unaffected by Item Ability Haste. | ทุก 4 วิขณะต่อสู้กับแชมเปี้ยน ทำดาเมจเวท 3% ของเลือดสูงสุดใส่แชมเปี้ยนใกล้ ๆ และฮีล 250% ของดาเมจนั้น (ไม่ได้รับผลจาก Item Haste) |
| counterTags | [] | ['ANTI_AD_ARMOR', 'ANTI_AP_BURST'] |

### Void Staff (`void_staff`)

Source: WrTrueMeta (https://wrtruemeta.com); WrTrueMeta lists no passive for Void Staff (stats only)

| field | old | new |
|---|---|---|
| statsSummaryTh | +95 AP, +40% Magic Pen | +95 AP, +40% เจาะเวท |
| passiveNameEn |  | No unique passive |
| passiveNameTh |  | ไม่มีพาสซีฟเฉพาะ |
| passiveDescEn |  | Void Staff has no unique passive in Wild Rift 7.3; its value is the 40% Magic Penetration stat against Magic Resist. |
| passiveDescTh |  | Void Staff ไม่มีพาสซีฟเฉพาะในไวลด์ริฟต์ 7.3 จุดเด่นคือสเตตัสเจาะเวท 40% ใช้รับมือศัตรูที่ซื้อต้านเวท |

### Whispering Circlet (`whispering_circlet`)

Source: WrTrueMeta (https://wrtruemeta.com); WrTrueMeta text; Mana Charge 2 per 10s per Riot notes (WrTrueMeta listed 3)

| field | old | new |
|---|---|---|
| passiveNameEn | Harmony | Harmony / Mana Charge |
| passiveNameTh | Harmony | Harmony / Mana Charge |
| passiveDescEn | Gain bonus Heal and Shield Power equal to 0.25% of max Mana and refund 25% of Mana spent. | Harmony: Gain bonus Heal and Shield Power equal to 0.25% of max Mana and refund 25% of Mana spent. Mana Charge: Mana expenditure grants 14 max Mana, up to 700, at which point Whispering Circlet transforms into Diadem of Songs. Triggers up to 2 times every 10 seconds. |
| passiveDescTh | Gain bonus Heal and Shield Power equal to 0.25% of max Mana and refund 25% of Mana spent. | Harmony: ได้พลังฮีลและโล่เท่ากับ 0.25% ของมานาสูงสุด และคืนมานา 25% ของที่ใช้ Mana Charge: ใช้มานาแล้วมานาสูงสุด +14 สูงสุด 700 แล้วเปลี่ยนเป็น Diadem of Songs (ทำงานได้ 2 ครั้งต่อ 10 วิ) |

## Runes

### Conqueror (`conqueror`)

Source: WrTrueMeta (https://wrtruemeta.com); per-stack AD/AP per Riot Wild Rift patch notes 7.3

| field | old | new |
|---|---|---|
| descEn | Gain stacks by damaging enemy champions. At maximum stacks, gain bonus damage and healing. | Attacks and abilities on enemy champions add a Conqueror stack (max one per attack or cast; lasts 6s, up to 6 stacks). Each stack grants 3-5 bonus AD or 5-8.33 AP (adaptive, by level). At full stacks, heal for 9% (melee) / 5% (ranged) of damage dealt to champions. |
| descTh | โจมตีหรือใช้สกิลเก็บสแตคเพิ่ม Adaptive Force และดูดเลือดเวท/กายภาพเมื่อเต็ม 6 สแตค | โจมตีหรือใช้สกิลโดนแชมเปี้ยนศัตรูได้ 1 สแตค (อยู่ 6 วิ ซ้อนสูงสุด 6) สแตคละ +3-5 AD หรือ +5-8.33 AP (Adaptive ตามเลเวล) เมื่อเต็มสแตคจะฮีล 9% (ระยะใกล้) / 5% (ระยะไกล) ของดาเมจที่ทำใส่แชมเปี้ยน |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Lethal Tempo (`lethal_tempo`)

Source: Riot Wild Rift patch notes 7.3 (Lethal Tempo rework, full text)

| field | old | new |
|---|---|---|
| descEn | Attacking champions stacks Attack Speed. At full stacks, attacks fire adaptive-damage bullets that scale with bonus Attack... | Basic attacks on enemy champions grant stacking Attack Speed: 8% (melee) / 6.4% (ranged) per stack, up to 6 stacks for 6s. At max stacks, attacks also fire a bullet dealing 9-30 (melee) / 6-24 (ranged) adaptive damage; each 1% bonus Attack Speed raises this damage by 1% (melee) / 0.67% (ranged). |
| descTh | โจมตีแชมเปี้ยนเพื่อเพิ่มความเร็วโจมตีสะสมและปลดขีดจำกัดความเร็วโจมตีเมื่อเต็มสแตค | ตีปกติโดนแชมเปี้ยนศัตรูได้ความเร็วโจมตีสแตคละ 8% (ระยะใกล้) / 6.4% (ระยะไกล) ซ้อนสูงสุด 6 สแตค นาน 6 วิ เมื่อเต็มสแตค การโจมตียิงกระสุนเพิ่มทำดาเมจ Adaptive 9-30 (ใกล้) / 6-24 (ไกล) และทุก 1% ความเร็วโจมตีโบนัสเพิ่มดาเมจนี้ 1% (ใกล้) / 0.67% (ไกล) |

### Fleet Footwork (`fleet_footwork`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Moving and attacking builds Energy. At 100 stacks, your next attack heals you and grants movement speed. | Moving, attacking and casting build Energy. At 100 Energy, your next attack heals for 15-110 (+15% bonus AD +10% AP), grants 20% Move Speed for 1s and 40% Attack Speed, and restores 8% missing mana or energy when it hits a champion. Healing is 35% (melee) / 15% (ranged) against minions and monsters. |
| descTh | เคลื่อนที่และโจมตีเพื่อชาร์จพลังงาน ฮีลเลือด ฟื้นฟูมานา/พลังงาน และวิ่งไวชั่วคราว | เดิน โจมตี และใช้สกิลเพื่อสะสม Energy เมื่อครบ 100 การโจมตีครั้งถัดไปฮีล 15-110 (+15% AD โบนัส +10% AP) ได้ความเร็วเคลื่อนที่ 20% นาน 1 วิ และความเร็วโจมตี 40% ถ้าตีโดนแชมเปี้ยนคืนมานาหรือพลังงาน 8% ของที่หายไป ฮีลเหลือ 35% (ใกล้) / 15% (ไกล) เมื่อตีมินเนี่ยนหรือมอนสเตอร์ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Empowerment (`empowerment`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Build pressure in combat to enhance your burst and follow-up damage during trades. | Hitting an enemy champion with 3 consecutive attacks deals 40-165 bonus adaptive damage (by level) and increases your damage dealt by 8% until you leave combat with champions. (4s Cooldown) |
| descTh | โจมตีปกติใส่ศัตรู 3 ครั้งสร้างโบนัสดาเมจจริงและทำให้เป้าหมายเปราะบางรับดาเมจแรงขึ้น | ตีแชมเปี้ยนศัตรูติดกัน 3 ครั้ง ทำดาเมจ Adaptive เพิ่ม 40-165 (ตามเลเวล) และเพิ่มดาเมจที่ทำทั้งหมด 8% จนกว่าจะออกจากการต่อสู้กับแชมเปี้ยน (คูลดาวน์ 4 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Electrocute (`electrocute`)

Source: WrTrueMeta (https://wrtruemeta.com); damage 60-210 per Riot Wild Rift patch notes 7.3b

| field | old | new |
|---|---|---|
| descEn | Deal bonus damage after hitting an enemy champion with 3 separate attacks or abilities. | Hitting an enemy champion with 3 separate attacks or abilities within 3s strikes them with lightning for 60-210 (by level) (+10% bonus AD +5% AP) adaptive damage. (Cooldown 20-13s) |
| descTh | โจมตีหรือใช้สกิลโดนแชมเปี้ยน 3 ครั้งใน 3 วินาทีเรียกสายฟ้าฟาดดาเมจเบิร์สสูง | โจมตีหรือใช้สกิลโดนแชมเปี้ยนศัตรู 3 ครั้งแยกกันภายใน 3 วิ จะเรียกสายฟ้าทำดาเมจ Adaptive 60-210 (ตามเลเวล) (+10% AD โบนัส +5% AP) (คูลดาวน์ 20-13 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Dark Harvest (`dark_harvest`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Damaging low-health champions harvests a soul and empowers your next harvest proc. | Damaging a champion below 50% Health deals 35 + 11 per soul (+10% bonus AD +5% bonus AP) adaptive damage and harvests their soul, permanently adding 11 damage. (20s Cooldown, reset to 1s on takedown) |
| descTh | ทำดาเมจใส่ศัตรูที่เลือดต่ำกว่า 50% เพื่อดูด Soul และเพิ่มดาเมจปะทุสะสมถาวรตลอดเกม | ทำดาเมจใส่แชมเปี้ยนที่เลือดต่ำกว่า 50% จะทำดาเมจ Adaptive 35 + 11 ต่อวิญญาณ (+10% AD โบนัส +5% AP โบนัส) และเก็บวิญญาณ เพิ่มดาเมจถาวรครั้งละ 11 (คูลดาวน์ 20 วิ รีเซ็ตเหลือ 1 วิ เมื่อได้คิลหรือแอสซิสต์) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Arcane Comet (`arcane_comet`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Damaging a champion with an ability calls down a comet, dealing bonus damage. | Damaging a champion with an ability hurls a comet at their location for 15-100 (+10% bonus AD +5% AP) adaptive damage, plus 2 per previous comet hit on champions. (Cooldown 16-8s) |
| descTh | ใช้สกิลโดนแชมเปี้ยนจะปล่อยดาวตกใส่ตำแหน่งเป้าหมาย และลดคูลดาวน์เมื่อโดนสกิลซ้ำ | ใช้สกิลโดนแชมเปี้ยนจะเรียกดาวหางลงตำแหน่งเป้าหมาย ทำดาเมจ Adaptive 15-100 (+10% AD โบนัส +5% AP) และแรงขึ้น 2 ต่อดาวหางที่เคยโดนแชมเปี้ยน (คูลดาวน์ 16-8 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Phase Rush (`phase_rush`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Hitting an enemy champion with 3 separate attacks or abilities grants movement speed and slow resistance. | Hitting a champion with 3 separate attacks or abilities within 4s grants 40-60% (melee) / 20-35% (ranged) Move Speed, 10 Ability Haste, and reduces your current basic ability cooldowns by 20%. (Cooldown 21-7s by level) |
| descTh | โจมตีหรือสกิลโดนแชมเปี้ยน 3 ครั้ง ได้ความเร็วเคลื่อนที่ ต้านสโลว์ และเร่งคูลดาวน์สกิล | โจมตีหรือใช้สกิลโดนแชมเปี้ยน 3 ครั้งแยกกันภายใน 4 วิ ได้ความเร็วเคลื่อนที่ 40-60% (ใกล้) / 20-35% (ไกล) เร่งสกิล 10 และลดคูลดาวน์สกิลพื้นฐานที่เหลืออยู่ 20% (คูลดาวน์ 21-7 วิ ตามเลเวล) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Summon Aery (`summon_aery`)

Source: WrTrueMeta (https://wrtruemeta.com); shield 20-100 per Riot Wild Rift patch notes 7.3b

| field | old | new |
|---|---|---|
| nameEn | Summon Aery | Aery |
| nameTh | Summon Aery (ภูตเฝ้ากาย) | Aery (ภูตเฝ้ากาย) |
| descEn | Your attacks and abilities send Aery to a target, dealing damage to enemies or shielding allies. | Attacks and abilities on an enemy champion send Aery to deal 15-70 (+10% bonus AD +5% AP) adaptive damage. Healing, shielding or buffing an ally sends Aery to shield them for 20-100 (+10% bonus AD +5% AP) for 2s. Aery must return to you before she can be sent again. |
| descTh | ส่ง Aery ไปทำดาเมจศัตรูเมื่อตอด หรือกางโล่ให้เพื่อนร่วมทีมเมื่อฮีล/บัฟ | ตีหรือใช้สกิลใส่แชมเปี้ยนศัตรูจะส่ง Aery ไปทำดาเมจ Adaptive 15-70 (+10% AD โบนัส +5% AP) ฮีล ใส่โล่ หรือบัฟเพื่อนจะส่ง Aery ไปให้โล่ 20-100 (+10% AD โบนัส +5% AP) นาน 2 วิ ต้องรอ Aery บินกลับก่อนจึงส่งได้อีก |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### First Strike (`first_strike`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Deal bonus damage for the first 3 seconds of combat with champions and gain gold. | Damaging an enemy champion within 0.25s of entering combat grants 10 gold and First Strike for 3s: deal 7% bonus true damage to that champion, then gain gold equal to 60% (melee) / 45% (ranged) of the bonus damage. (Cooldown 20-13s) |
| descTh | เปิดดาเมจก่อนศัตรูเพื่อทำโบนัสดาเมจจริง +7% และรับโบนัสทองจากการต่อสู้ 3 วินาที | ทำดาเมจใส่แชมเปี้ยนศัตรูภายใน 0.25 วิ หลังเริ่มการต่อสู้ ได้ 10 ทองและสถานะ First Strike 3 วิ ทำดาเมจจริงเพิ่ม 7% ใส่แชมเปี้ยนนั้น เมื่อหมดเวลาได้ทองเท่ากับ 60% (ใกล้) / 45% (ไกล) ของดาเมจโบนัส (คูลดาวน์ 20-13 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Grasp of the Undying (`grasp_undying`)

Source: WrTrueMeta (https://wrtruemeta.com); 3% damage / +8 Health per Riot Wild Rift patch notes 7.3b

| field | old | new |
|---|---|---|
| descEn | Every 4 seconds in combat, your next attack against a champion deals bonus damage and heals you. | In combat you gain a stack each second; at 4 stacks your next attack on an enemy champion within 6s deals 3% of your max Health as bonus magic damage, heals 1.3% max Health, and permanently grants 8 max Health. Ranged champions get 40% of these effects. |
| descTh | อยู่ในคอมแบต 3 วินาที แล้วตีทำโบนัสดาเมจเวท ฮีลตัวเอง และเพิ่มพลังชีวิตสูงสุดถาวร | ระหว่างต่อสู้ได้ 1 สแตคต่อวินาที ครบ 4 สแตคแล้วการตีแชมเปี้ยนศัตรูครั้งถัดไปภายใน 6 วิ ทำดาเมจเวทเพิ่ม 3% ของเลือดสูงสุดของคุณ ฮีล 1.3% ของเลือดสูงสุด และได้เลือดสูงสุดถาวร +8 แชมป์ระยะไกลได้ผลเพียง 40% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Guardian (`guardian`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Protect nearby allies with a reactive shield and movement burst when they are threatened. | Guard allies within 350 units and allies you target with abilities for 2.5s. If you or a guarded ally take more than 70-240 damage, both gain a shield of 40-165 (+6% bonus Health +15% AP) for 1.5s. (Cooldown 55-25s) |
| descTh | กางโล่ป้องกันและเร่งความเร็วเคลื่อนที่ให้ตัวเองและเพื่อนใกล้ตัวเมื่ออีกฝ่ายโดนเบิร์ส | คุ้มกันเพื่อนในระยะ 350 หน่วยและเพื่อนที่คุณใช้สกิลใส่ นาน 2.5 วิ ถ้าคุณหรือเพื่อนที่คุ้มกันโดนดาเมจเกิน 70-240 ทั้งคู่ได้โล่ 40-165 (+6% เลือดโบนัส +15% AP) นาน 1.5 วิ (คูลดาวน์ 55-25 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Ice Overlord (`ice_overlord`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Immobilizing an enemy champion creates icy beams and a frozen zone that slows enemies inside. | Immobilizing an enemy champion creates ice beneath them for 3s that slows enemies inside by 15% (+1% bonus Health), lingering 1.5s. You gain 35 (+75% bonus) Armor and Magic Resist; after 2.5s the ice explodes for 15-100 (+5% bonus Health) magic damage around you. |
| descTh | หยุดการเคลื่อนไหวแชมเปี้ยนศัตรูเพื่อสร้างลำแสงน้ำแข็งและเขตพื้นเย็นสโลว์ศัตรูรอบข้าง | ทำให้แชมเปี้ยนศัตรูขยับไม่ได้จะสร้างพื้นน้ำแข็ง 3 วิ สโลว์ศัตรูที่อยู่บนพื้น 15% (+1% เลือดโบนัส) และค้างต่ออีก 1.5 วิ คุณได้เกราะและต้านเวท 35 (+75% ของค่าโบนัส) หลัง 2.5 วิ น้ำแข็งระเบิดทำดาเมจเวท 15-100 (+5% เลือดโบนัส) รอบตัว |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Cheap Shot (`cheap_shot`)

Source: WrTrueMeta (https://wrtruemeta.com); cooldown 5s per Riot Wild Rift patch notes 7.3b

| field | old | new |
|---|---|---|
| descEn | Deal bonus true damage to movement-impaired enemies. | Deal 10-45 bonus true damage to enemies whose movement is impaired. (5s Cooldown) |
| descTh | สร้างโบนัสดาเมจจริงเพิ่มเมื่อโจมตีศัตรูที่ติดสโลว์หรือโดน CC หยุดการเคลื่อนที่ | ทำดาเมจจริงเพิ่ม 10-45 ใส่ศัตรูที่ถูกจำกัดการเคลื่อนที่ (คูลดาวน์ 5 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Empowered Attack (`empowered_attack`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Periodically empower your next attack to deal bonus adaptive damage. | Every 8s your next attack deals 20-60 bonus adaptive damage. Ranged champions deal 80% of this. |
| descTh | ทุก ๆ ช่วงเวลา การตีปกติหรือสกิลครั้งแรกใส่แชมเปี้ยนจะทำโบนัสดาเมจแบบปรับตามค่าสถานะ | ทุก 8 วิ การโจมตีครั้งถัดไปทำดาเมจ Adaptive เพิ่ม 20-60 แชมป์ระยะไกลทำได้ 80% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Sudden Impact (`sudden_impact`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Deal bonus true damage after using mobility or exiting stealth. | For 4s after a dash, leap, blink, teleport or leaving stealth, damaging an enemy champion deals 15-65 bonus true damage (+5 at level 5, +5 more and 10% Move Speed for 1.5s at level 9). (10s Cooldown) |
| descTh | หลังพุ่ง วาร์ป หรือออกจากล่องหน ได้เจาะเกราะและเจาะต้านเวทชั่วคราว | ภายใน 4 วิ หลังแดช กระโดด วาร์ป เทเลพอร์ต หรือออกจากล่องหน การทำดาเมจใส่แชมเปี้ยนศัตรูทำดาเมจจริงเพิ่ม 15-65 (เลเวล 5 เพิ่มอีก 5, เลเวล 9 เพิ่มอีก 5 และได้ความเร็วเคลื่อนที่ 10% นาน 1.5 วิ) (คูลดาวน์ 10 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Chain Assault (`chain_assault`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Reward chained attacks and abilities on the same target with stronger combo pressure. | Hitting an enemy champion with an active ability marks them; your next 2 attacks or ability casts on them deal 12-38 (+3% bonus AD +1.5% bonus AP) bonus adaptive damage. (15s Cooldown) |
| descTh | โจมตีหรือใช้สกิลต่อเนื่องใส่แชมเปี้ยนตัวเดิมเพื่อเสริมแรงระเบิดคอมโบ | ใช้สกิลกดโดนแชมเปี้ยนศัตรูจะติดเครื่องหมาย การโจมตีหรือสกิล 2 ครั้งถัดไปใส่เป้านั้นทำดาเมจ Adaptive เพิ่ม 12-38 (+3% AD โบนัส +1.5% AP โบนัส) (คูลดาวน์ 15 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Hubris (`hubris`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Champion takedowns after damaging an enemy grant a temporary burst of adaptive force. | A champion takedown within 3s of damaging them grants 5 + 1 per champion kill you have scored Adaptive Force for 30s. |
| descTh | ได้สแตค Adaptive Force ชั่วคราวเมื่อมีส่วนร่วมโค่นล้มแชมเปี้ยนศัตรู | ได้คิลหรือแอสซิสต์แชมเปี้ยนภายใน 3 วิ หลังทำดาเมจใส่ จะได้ Adaptive Force 5 + 1 ต่อจำนวนคิลแชมเปี้ยนที่คุณทำได้ นาน 30 วิ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Tyrant (`tyrant`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Strengthen your damage output when brawling aggressively at close range. | Damaging a champion below 50% Health deals 20-70 (+6% bonus AD +3% AP) bonus adaptive damage. (10s Cooldown) |
| descTh | เพิ่มดาเมจเมื่อปะทะบวกกับแชมเปี้ยนศัตรูในระยะประชิดอย่างดุดัน | ทำดาเมจใส่แชมเปี้ยนที่เลือดต่ำกว่า 50% ทำดาเมจ Adaptive เพิ่ม 20-70 (+6% AD โบนัส +3% AP) (คูลดาวน์ 10 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Eyeball Collector (`eyeball_collector`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Gain adaptive force by collecting takedown stacks from enemy champions and epic monsters. | Champion and epic monster takedowns grant 1.5 AD or 3 AP (adaptive), stacking up to 8 times (12 AD or 24 AP). |
| descTh | เก็บสแตคเพิ่ม AD/AP ถาวรทุกครั้งที่มีส่วนร่วมสังหารแชมเปี้ยนศัตรู | ได้คิลหรือแอสซิสต์แชมเปี้ยนหรือมอนสเตอร์ใหญ่ได้ 1.5 AD หรือ 3 AP (Adaptive) ซ้อนสูงสุด 8 ครั้ง (12 AD หรือ 24 AP) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Relentless Hunter (`relentless_hunter`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Gain out-of-combat movement speed, then stack more through champion and epic monster takedowns. | Gain 10 out-of-combat Move Speed, plus 2 more per champion or epic monster takedown (up to 5 stacks). |
| descTh | เพิ่มความเร็วเคลื่อนที่นอกการต่อสู้ และสะสมเพิ่มเมื่อสังหารแชมเปี้ยน/มอนสเตอร์ใหญ่ | ได้ความเร็วเคลื่อนที่นอกการต่อสู้ 10 และเพิ่มอีก 2 ต่อการคิลหรือแอสซิสต์แชมเปี้ยนหรือมอนสเตอร์ใหญ่ (สูงสุด 5 สแตค) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Zombie Ward (`zombie_ward`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Takedowns on enemy wards spawn a Zombie Ward and grant adaptive power stacks. | Takedowns on enemy wards spawn a Zombie Ward that grants vision for 120s and give 3 AD or 6 AP (adaptive), up to 5 stacks. |
| descTh | ทำลายวอร์ดศัตรูเพื่อเสกวอร์ดซอมบี้และรับโบนัส AD/AP สะสมถาวร | ทำลายหรือช่วยทำลายวอร์ดศัตรูจะเกิด Zombie Ward ให้วิชั่น 120 วิ และได้ 3 AD หรือ 6 AP (Adaptive) ซ้อนสูงสุด 5 สแตค |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Battle Zeal (`battle_zeal`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | While in combat with an enemy champion, gain stacking basic ability damage amplification. | While in combat with an enemy champion, gain 1.4% basic ability damage against them every 1s, up to 4.2%. |
| descTh | ขณะต่อสู้กับแชมเปี้ยน สะสมเปอร์เซ็นต์เพิ่มความแรงสกิลพื้นฐานขึ้นเรื่อย ๆ | ระหว่างต่อสู้กับแชมเปี้ยนศัตรู สกิลพื้นฐานทำดาเมจใส่เป้านั้นแรงขึ้น 1.4% ทุก 1 วิ สูงสุด 4.2% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Brutal (`brutal`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Attacks deal bonus adaptive damage to enemy champions. | Attacks deal 5 (+6% bonus AD +3% AP) bonus adaptive damage to enemy champions. |
| descTh | เพิ่มโบนัสดาเมจกายภาพ/เวทแบบปรับตามสายบนการโจมตีปกติใส่แชมเปี้ยน | การโจมตีทำดาเมจ Adaptive เพิ่ม 5 (+6% AD โบนัส +3% AP) ใส่แชมเปี้ยนศัตรู |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Triumph (`triumph`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Champion takedowns restore missing health, max mana or energy, and grant movement speed. | Champion takedowns restore 10% missing Health and 10% max Mana or Energy, and grant 35 Move Speed for 2s. |
| descTh | หลังสังหารหรือช่วยเหลือ ฟื้นฟูพลังชีวิตตามเลือดที่หายไปและทำดาเมจใส่ศัตรูเลือดน้อยแรงขึ้น | คิลหรือแอสซิสต์แชมเปี้ยนจะฟื้นเลือด 10% ของที่หายไป คืนมานาหรือพลังงาน 10% ของค่าสูงสุด และได้ความเร็วเคลื่อนที่ 35 นาน 2 วิ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Coup de Grace (`coup_de_grace`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Deal bonus damage to low-health enemies. | Deal 8% more adaptive damage to enemies below 40% Health. |
| descTh | ทำดาเมจใส่แชมเปี้ยนที่พลังชีวิตต่ำกว่า 40% แรงขึ้น +8% | ทำดาเมจ Adaptive แรงขึ้น 8% ใส่ศัตรูที่เลือดต่ำกว่า 40% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Cut Down (`cut_down`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | You deal bonus adaptive damage (except true damage) to enemy champions above 60% health. | Attacks deal 6.57% bonus adaptive damage to enemy champions above 60% Health. |
| descTh | สร้างโบนัสดาเมจเพิ่มสูงขึ้นใส่แชมเปี้ยนศัตรูที่มีพลังชีวิตสูงสุดมากกว่าคุณ | การโจมตีทำดาเมจ Adaptive เพิ่ม 6.57% ใส่แชมเปี้ยนศัตรูที่เลือดมากกว่า 60% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Last Stand (`last_stand`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Deal more damage to champions while you are low on health. | While below 60% Health, attacks on enemy champions deal 5-11% bonus adaptive damage. |
| descTh | ยิ่งพลังชีวิตตัวเองเหลือน้อย ยิ่งสร้างโบนัสดาเมจใส่ศัตรูแรงขึ้นสูงสุด +11% | ขณะเลือดต่ำกว่า 60% การโจมตีใส่แชมเปี้ยนศัตรูทำดาเมจ Adaptive เพิ่ม 5-11% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Legend: Alacrity (`legend_alacrity`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Alacrity in Wild Rift: Gain permanent attack speed by taking down champions, monsters, and minions. | Takedowns on champions, monsters and minions grant 3% bonus Attack Speed per stack, up to 18%. |
| descTh | ฟาร์มและโค่นศัตรูเพื่อสะสมความเร็วโจมตีถาวรสูงสุด +20% | คิลหรือแอสซิสต์แชมเปี้ยน มอนสเตอร์ และมินเนี่ยน ได้ความเร็วโจมตีโบนัส 3% ต่อสแตค สูงสุด 18% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Legend: Bloodline (`legend_bloodline`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Bloodline in Wild Rift: Gain permanent omnivamp by taking down champions, monsters, and minions. | Takedowns on champions, monsters and minions grant 1% Omnivamp per stack, up to 7%. |
| descTh | ฟาร์มและโค่นศัตรูเพื่อสะสมค่า Omnivamp ดูดเลือดถาวร | คิลหรือแอสซิสต์แชมเปี้ยน มอนสเตอร์ และมินเนี่ยน ได้ Omnivamp 1% ต่อสแตค สูงสุด 7% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Legend: Haste (`legend_haste`)

Source: Riot Wild Rift patch notes 7.3 (Legend: Haste, full text)

| field | old | new |
|---|---|---|
| descEn | Haste in Wild Rift: Gain up to 15 Ability Haste through champion takedowns and monster or minion kills. | Takedowns and killing monsters and minions grant 1.5 Ability Haste per stack, up to 15 Ability Haste. Replaced Legend: Tenacity in 7.3. |
| descTh | ฟาร์มและโค่นศัตรูเพื่อสะสม Ability Haste สูงสุด +15 ถาวร | คิลหรือแอสซิสต์ และการฆ่ามอนสเตอร์และมินเนี่ยน ได้เร่งสกิล 1.5 ต่อสแตค สูงสุด 15 (มาแทน Legend: Tenacity ในแพตช์ 7.3) |

### Courage of the Colossus (`courage_colossus`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Immobilizing enemy champions grants a defensive shield for frontline engages. | Immobilizing an enemy champion grants a shield of 25-45 (+1% max Health) for 3s. (18s Cooldown) |
| descTh | เมื่อหยุดการเคลื่อนที่แชมเปี้ยนศัตรู (CC) จะได้โล่ป้องกันชั่วคราวตาม Max HP | ทำให้แชมเปี้ยนศัตรูขยับไม่ได้จะได้โล่ 25-45 (+1% เลือดสูงสุด) นาน 3 วิ (คูลดาวน์ 18 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Demolish (`demolish`)

Source: Riot Wild Rift patch notes 7.3 (Demolish, full text)

| field | old | new |
|---|---|---|
| descEn | Three basic attacks against a turret trigger bonus physical damage that scales with your maximum Health. | After hitting a turret with 3 basic attacks, melee champions deal 85 + 28% max Health and ranged champions 50 + 20% max Health bonus physical damage to it. |
| descTh | ชาร์จพลังงานใกล้ป้อมศัตรูเพื่อฟาดโบนัสดาเมจใส่ป้อมตามพลังชีวิตสูงสุด | หลังตีป้อม 3 ครั้ง แชมป์ระยะใกล้ทำดาเมจกายภาพเพิ่ม 85 + 28% เลือดสูงสุดของคุณ ส่วนแชมป์ระยะไกลทำ 50 + 20% เลือดสูงสุด |

### Font of Life (`font_of_life`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Damaging enemy champions heals you and the lowest-health nearby ally after a short cooldown. | When your attacks or abilities hit an enemy champion, heal yourself for 1% max Health (+5% AP) and the lowest-Health nearby ally for 1.5% of your max Health (+5% AP). Melee champions get 130% effectiveness. (15s Cooldown) |
| descTh | ติดสัญลักษณ์เมื่อสโลว์/CC ศัตรู เพื่อให้ตัวเองและเพื่อนร่วมทีมที่ตีศัตรูนั้นฮีลเลือด | เมื่อโจมตีหรือสกิลโดนแชมเปี้ยนศัตรู ฮีลตัวเอง 1% ของเลือดสูงสุด (+5% AP) และฮีลเพื่อนใกล้ ๆ ที่เลือดน้อยที่สุด 1.5% ของเลือดสูงสุดของคุณ (+5% AP) แชมป์ระยะใกล้ได้ผล 130% (คูลดาวน์ 15 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Unshakeable (`unshakeable`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Gain bonus armor and magic resist, increasing further when surrounded by enemies. | Gain 3% Armor and Magic Resist, plus 2% per nearby enemy champion. With 3 enemy champions nearby, also gain 20% Slow Resist. |
| descTh | เพิ่มเกราะและต้านเวทพื้นฐาน และเพิ่มขึ้นอีกเมื่อถูกรุมใกล้ศัตรูหลายตัว | ได้เกราะและต้านเวท 3% และเพิ่มอีก 2% ต่อแชมเปี้ยนศัตรูที่อยู่ใกล้ ถ้ามีศัตรูใกล้ครบ 3 ตัว ได้ต้านทานสโลว์ 20% ด้วย |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Bone Plating (`bone_plating`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | After taking damage from a champion, the next 3 instances of champion damage are reduced. | After taking damage from an enemy champion, the next 3 attacks or abilities from enemy champions within 1.5s deal 30-60 (by level) less damage. (40s Cooldown) |
| descTh | ลดดาเมจจากคอมโบ 3 ฮิตถัดไปของศัตรู ช่วยกันตัวเบิร์สและล้วง | หลังโดนดาเมจจากแชมเปี้ยนศัตรู การโจมตีหรือสกิล 3 ครั้งถัดไปจากแชมเปี้ยนศัตรูภายใน 1.5 วิ ทำดาเมจลดลง 30-60 (ตามเลเวล) (คูลดาวน์ 40 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Nullifying Orb (`nullifying_orb`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | When incoming magic damage would drop you low, gain a protective magic shield. | If champion damage drops you below 35% Health, gain a 60-180 (by level) shield for 4s. (60s Cooldown) |
| descTh | สร้างโล่กันดาเมจชั่วคราวอัตโนมัติเมื่อพลังชีวิตลดลงต่ำกว่า 35% | ถ้าดาเมจจากแชมเปี้ยนทำให้เลือดเหลือต่ำกว่า 35% จะได้โล่ 60-180 (ตามเลเวล) นาน 4 วิ (คูลดาวน์ 60 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Second Wind (`second_wind`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | After taking damage from a champion, regenerate health over time. | Regenerate 5 Health every 5s. After taking damage from an enemy champion, regenerate 3 (+1.5% missing Health) over 5s. Doubled for melee champions. |
| descTh | ฟื้นฟูเลือดต่อเนื่องเป็นเวลา 5 วินาทีหลังโดนแชมเปี้ยนศัตรูตอด | ฟื้นเลือด 5 ทุก 5 วิ หลังโดนดาเมจจากแชมเปี้ยนศัตรู ฟื้นเลือด 3 (+1.5% ของเลือดที่หายไป) ใน 5 วิ แชมป์ระยะใกล้ได้ผลเป็น 2 เท่า |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Overgrowth (`overgrowth`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Gain permanent maximum health when nearby minions or monsters die. | Every 3 monsters or minions that die near you permanently grant 3 max Health, with no cap. At 30 stacks, also gain 3% max Health. |
| descTh | ดูดซับสแตคเพิ่ม Max HP ถาวรเมื่อมินเนี่ยนหรือมอนสเตอร์ตายใกล้ตัว | ทุก ๆ มอนสเตอร์หรือมินเนี่ยน 3 ตัวที่ตายใกล้คุณ ได้เลือดสูงสุดถาวร +3 ไม่จำกัด เมื่อครบ 30 สแตคได้เลือดสูงสุดเพิ่ม 3% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Perseverance (`perseverance`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Gain tenacity and bonus defenses while immobilized. | Gain 10% Tenacity. While immobilized, gain 10-15 Armor and Magic Resist for 1.5s (refreshes on each new immobilize). |
| descTh | ได้ Tenacity ลดเวลาติด CC และเพิ่มเกราะ/ต้านเวททันทีเมื่อโดน CC | ได้ Tenacity 10% ขณะถูกทำให้ขยับไม่ได้ ได้เกราะและต้านเวท 10-15 นาน 1.5 วิ (รีเฟรชเมื่อโดนซ้ำ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Revitalize (`revitalize`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Healing and shielding are stronger, especially on low-health targets. | Your heals and shields are 5% stronger, plus another 10% on targets below 40% Health. |
| descTh | เสริมพลังการฮีลและโล่ที่มอบให้ตัวเองและเพื่อนร่วมทีมให้แรงขึ้น | ฮีลและโล่ของคุณแรงขึ้น 5% และแรงขึ้นอีก 10% เมื่อเป้าหมายเลือดต่ำกว่า 40% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Axiom Arcanist (`axiom_arcanist`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Empower your spell-focused burst with extra damage and scaling for ability-heavy champions. | Your ultimate deals 10% more damage, healing and shielding (5% for area damage). Champion takedowns reduce its remaining cooldown by 7%. |
| descTh | เสริมพลังสกิลและอัลติเมตให้แรงขึ้นและลดคูลดาวน์เมื่อมีส่วนร่วมโค่นศัตรู | อัลติทำดาเมจ ฮีล และโล่แรงขึ้น 10% (ดาเมจวงกว้างเพิ่ม 5%) คิลหรือแอสซิสต์แชมเปี้ยนลดคูลดาวน์อัลติที่เหลือ 7% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Botanist (`botanist`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Destroying plants grants gold and empowers Honeyfruit, Scryer's Bloom, and Blast Cones. | Destroying a plant grants 10 gold and empowers it: Soulflowers give 100% bonus gold, Honeyfruit heals 20% more, Scryer's Bloom vision lasts 20% longer, and Blast Cone grants 40% Move Speed for 2.5s after the knockback. |
| descTh | ทำลายผลไม้ในป่าเพื่อรับโบนัสทองและเพิ่มพลังฮีล/เอฟเฟกต์ของ Honeyfruit | ทำลายพืชได้ 10 ทองและเสริมพลังพืช: Soulflower ได้ทองเพิ่ม 100%, Honeyfruit ฮีลเพิ่ม 20%, วิชั่นจาก Scryer's Bloom อยู่นานขึ้น 20% และ Blast Cone ให้ความเร็วเคลื่อนที่ 40% นาน 2.5 วิ หลังกระเด็น |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Hextech Flashtraption (`hextech_flashtraption`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | While Flash is on cooldown, it is replaced by Hexflash. | While Flash is on cooldown, it is replaced by Hexflash: channel up to 2s, then blink to the target location (channels shorter than 1s travel as if 1s). (18s Cooldown) |
| descTh | เปลี่ยนช่อง Flash เป็น Hexflash ชาร์จพุ่งข้ามกำแพงได้ขณะ Flash กำลังติดคูลดาวน์ | ขณะ Flash ติดคูลดาวน์ จะถูกแทนด้วย Hexflash: ชาร์จได้นานสุด 2 วิ แล้ววาร์ปไปยังจุดที่เลือก (ชาร์จไม่ถึง 1 วิ จะไปได้ระยะเท่าชาร์จ 1 วิ) (คูลดาวน์ 18 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Manaflow Band (`manaflow_band`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Hitting an enemy champion with an ability permanently increases your maximum mana. | Hitting an enemy champion with an ability or empowered attack permanently grants 30 max Mana, up to 300. |
| descTh | ใช้สกิลโดนแชมเปี้ยนเพื่อเพิ่ม Max Mana ถาวรและช่วยฟื้นฟูมานา | ใช้สกิลหรือการโจมตีเสริมพลังโดนแชมเปี้ยนศัตรู ได้มานาสูงสุดถาวร +30 สูงสุด 300 |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Absolute Focus (`absolute_focus`)

Source: WrTrueMeta (https://wrtruemeta.com); threshold and values per Riot Wild Rift patch notes 7.3g

| field | old | new |
|---|---|---|
| descEn | While above 70% health, gain bonus adaptive force. | While above 70% Health, gain 2-18 AD or 3.3-30 AP (adaptive, by level). |
| descTh | เมื่อมีพลังชีวิตเกิน 70% จะได้รับโบนัส Adaptive Force เพิ่มพลังโจมตี/เวท | ขณะเลือดมากกว่า 70% ได้ 2-18 AD หรือ 3.3-30 AP (Adaptive ตามเลเวล) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Celerity (`celerity`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Gain bonus movement speed and enhance other movement speed effects. | Gain 2% Move Speed, and all Move Speed bonuses on you are 7% stronger. |
| descTh | เพิ่มความเร็วเคลื่อนที่พื้นฐานและเสริมประสิทธิภาพของบัฟวิ่งไวทั้งหมด | ได้ความเร็วเคลื่อนที่ 2% และโบนัสความเร็วเคลื่อนที่ทั้งหมดที่ได้รับแรงขึ้น 7% |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Transcendence (`transcendence`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Gain ability haste, then reduce a basic ability's cooldown after it hits at level 9. | Gain 5 Ability Haste at level 1 and 5 more at level 5. From level 9, hitting with a basic ability reduces its cooldown by 8%. (8s Cooldown) |
| descTh | เพิ่ม Ability Haste ตามเลเวล และลดคูลดาวน์สกิลพื้นฐานเมื่อโค่นศัตรูได้ที่ Lv 11 | ได้เร่งสกิล 5 ที่เลเวล 1 และอีก 5 ที่เลเวล 5 ตั้งแต่เลเวล 9 สกิลพื้นฐานที่โดนเป้าจะลดคูลดาวน์ของสกิลนั้น 8% (คูลดาวน์ 8 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Gathering Storm (`gathering_storm`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Gain increasing adaptive force every few minutes as the game goes on. | From 6 minutes, gain AD or AP (adaptive) every 3 minutes, totaling 2/5/9/14... AD or 4/10/18/28... AP. |
| descTh | รับโบนัส AD/AP สะสมเพิ่มขึ้นเรื่อย ๆ ทุก 3 นาทีตลอดเกม | ตั้งแต่นาทีที่ 6 ได้ AD หรือ AP (Adaptive) ทุก 3 นาที รวมเป็น 2/5/9/14... AD หรือ 4/10/18/28... AP |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Ixtali Seedjar (`ixtali_seedjar`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Plants hit by you or allies drop seeds that can replace your trinket temporarily. | Destroying a plant gives you a seed that replaces your trinket for 60s; planted seeds mature and self-destruct shortly after. Allies destroying plants also drop seeds. Available from 2:00; each plant has a 30s cooldown. |
| descTh | เก็บเมล็ดผลไม้ในป่ามาปลูกในจุดที่ต้องการเพื่อฮีล เปิดแมป หรือกระโดดข้ามกำแพง | ทำลายพืชได้เมล็ดที่แทนช่องเครื่องราง 60 วิ ปลูกแล้วจะโตและแตกเองในไม่ช้า เพื่อนทำลายพืชก็ทิ้งเมล็ดให้เก็บได้ ใช้ได้ตั้งแต่นาที 2:00 พืชแต่ละต้นมีคูลดาวน์ 30 วิ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Nimbus Cloak (`nimbus_cloak`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | After casting a summoner spell, gain movement speed and slow resistance. | Casting a summoner spell grants 10-40% bonus Move Speed (by that spell's cooldown) for 3s. |
| descTh | หลังกด Summoner Spell จะวิ่งเร็วขึ้นและเดินทะลุมินเนี่ยนได้ชั่วคราว | ใช้สกิลซัมมอนเนอร์ได้ความเร็วเคลื่อนที่ 10-40% (ตามคูลดาวน์ของสกิลนั้น) นาน 3 วิ |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

### Scorch (`scorch`)

Source: WrTrueMeta (https://wrtruemeta.com)

| field | old | new |
|---|---|---|
| descEn | Your next ability hit sets champions ablaze, dealing bonus magic damage. | Dealing ability damage to a champion deals an extra 21-49 magic damage after 1s. (8s Cooldown) |
| descTh | สกิลโดนแชมเปี้ยนศัตรูจะเผาทำโบนัสดาเมจเวทเพิ่มเติมทุก 8 วินาที | ใช้สกิลทำดาเมจใส่แชมเปี้ยน จะทำดาเมจเวทเพิ่ม 21-49 หลัง 1 วิ (คูลดาวน์ 8 วิ) |
| sourceType | OFFICIAL_PATCH_NOTES | CUSTOM_USER_PACK |

