# RiftWise

[![Android CI](https://github.com/yooyoo78/RiftWise/actions/workflows/android-ci.yml/badge.svg)](https://github.com/yooyoo78/RiftWise/actions/workflows/android-ci.yml)
[![Release Signed APK](https://github.com/yooyoo78/RiftWise/actions/workflows/release-signed.yml/badge.svg?event=push)](https://github.com/yooyoo78/RiftWise/actions/workflows/release-signed.yml)
[![Daily Stats Pack](https://github.com/yooyoo78/RiftWise/actions/workflows/daily-stats.yml/badge.svg)](https://github.com/yooyoo78/RiftWise/actions/workflows/daily-stats.yml)
[![Patch Watch](https://github.com/yooyoo78/RiftWise/actions/workflows/patch-watch.yml/badge.svg)](https://github.com/yooyoo78/RiftWise/actions/workflows/patch-watch.yml)

**RiftWise** คือแอปพลิเคชันผู้ช่วยเล่นเกม **League of Legends: Wild Rift** สไตล์ Modern Retro แบบ All-in-One ครอบคลุมระบบวิเคราะห์ Draft & Counter, Free Floating Overlay Hub, Hybrid AI Coach (Text & Screen Vision) และระบบ Standalone Signed OTA Data Pack สมบูรณ์แบบในตัวเอง

---

## 📌 เวอร์ชันปัจจุบัน: v1.5.2 (versionCode 15)
* **เป้าหมายข้อมูลเกม:** Wild Rift Official Patch 7.3i
* **ความต้องการระบบ:** Android 8.0 (API Level 26) ขึ้นไป, แนะนำ Android 10+

### 📋 บันทึกการอัปเดตเวอร์ชัน v1.5.2 (Release Checklist)
- [x] Merge pull request #9 from yooyoo78/feat/rebrand-riftwise-drawer-swipe
- [x] fix(ui): read layout direction from composition in drawer edge swipe #by Hark
- [x] feat(ui): rebrand user-visible WR-AI text to RiftWise and open drawer by edge swipe #by Hark
- [x] chore(data): standalone signed OTA pack #27 (Patch 7.3i)
- [x] Clean up version log and remove outdated release notes
- [x] Merge pull request #8 from yooyoo78/fix/items-ingame-check
- [x] fix(data): match 5 items to in-game tooltips (Hullbreaker MS stat, Horizon Focus range, core items) #by Hark
- [x] chore(data): standalone signed OTA pack #26 (Patch 7.3i)
- [x] Merge pull request #7 from yooyoo78/fix/patch-info-sync
- [x] fix(data): fill Patch 7.3i details (11 changes) in core + bundled pack, README to 7.3i #by Hark
- [x] ci(patch): sync README patch number, fail loud on empty patch details, run Python patch checks #by Hark
- [x] fix(tools): parse official Riot patch notes into changes, refresh empty patches, derive pack sourceLabel #by Hark
- [x] chore(data): standalone signed OTA pack #25 (Patch 7.3i)
- [x] Merge pull request #6 from yooyoo78/fix/data-items-runes
- [x] fix(data): emit full corrected item entries so the 7.3f seed gets 7.3i values #by Hark

### 📋 บันทึกการอัปเดตเวอร์ชัน v1.5.1 (Release Checklist)
- [x] fix(overlay): keep AI quick-ask reachable and put See more inline with card title #by Hark
- [x] feat(capture): lane picker before capture and confirm screen after scan #by Hark
- [x] feat(overlay): add compact 1v5 tab reusing analyzer state #by Hark
- [x] feat(overlay): expandable compact cards for Coach and Counter tabs #by Hark
- [x] test(domain): lane resolution (user override, duplicates, unassigned) #by Hark
- [x] feat(domain): pure lane resolution for scanned rosters #by Hark
- [x] refactor(overlay): split tab cards into per-tab files + shared ExpandableOverlayCard #by Hark

### 📋 บันทึกการอัปเดตเวอร์ชัน v1.5.0 (Release Checklist)
- [x] fix(ui): add missing Surface import in RiftCompanionApp
- [x] fix(ui): place quick actions above hero banner to keep above-the-fold layout
- [x] feat(ui): redesign theme and layout with Deep Carbon & Pop Contrast (Marvie style)
- [x] test(meta): fix case-insensitive assertion for Thresh flay tip
- [x] feat(meta): add B1 MetaTrendsMoversCard, expand curated ability tips, and remove legacy scraper scripts
- [x] Merge pull request #4 from yooyoo78/feat/standalone-ota-automation
- [x] Merge pull request #3 from yooyoo78/main
- [x] chore(data): standalone signed OTA pack #24 (Patch 7.3i)
- [x] Merge pull request #2 from yooyoo78/feat/standalone-ota-automation
- [x] feat(ci): standalone OTA patch sync, official overrides, signing & auto-close issue
- [x] Add files via upload
- [x] Fix Release Signed APK badge link in README
---

## ⚡ ฟีเจอร์หลัก (Key Features)

### 1. 🪟 Free Floating Overlay & Bubble Hub
- หน้าต่างลอยพร้อม Bubble ลอยบนหน้าจอเกม เคลื่อนย้ายได้อย่างอิสระ แตะเพื่อพับเก็บหรือขยาย
- ปรับขนาดหน้าต่างลอย (Small, Medium, Large) และอัตราส่วนหน้าจอ (Auto, 4:3, 16:9, Compact Phone)
- ปุ่มสแกนหน้าจอแบบ Zero-Occlusion ซ่อนหน้าต่างลอยชั่วคราวขณะแคปภาพ เพื่อไม่ให้มีอะไรบังข้อมูลในเกม
- ปิดหน้าต่างลอยถาวรได้ทันทีจาก Notification Bar เพียงแตะเดียว

### 2. 🎨 4 Earth-Tone Retro Minimalist Themes
- **Vintage Terracotta:** สีดินเผา แดดอุ่น และสีทรายนุ่มนวล บนพื้นหลังถ่านอุ่นลึก
- **Sepia Espresso:** กาแฟคั่วเข้ม ตัดกับสีทองกระดาษสา (Parchment Gold) สไตล์สมุดบันทึกนักวางแผน
- **Sage Olive:** เขียวเสจพฤกษศาสตร์และโอลีฟวินเทจ ผ่อนคลายสายตา
- **Basalt & Sandstone:** ดำสนิทหินบะซอลต์ ตัดกับสีหินทรายโบราณ มินิมอล คมกริบ สไตล์ OLED

### 3. 🧠 Hybrid AI Coach & Live Screen Vision
- **Local-First Zero Latency:** ให้คำแนะนำแก้ทางและบิลด์ไอเทมเบื้องต้นได้ทันที 0 วินาทีแบบออฟไลน์
- **Dynamic BYOK (Bring Your Own Key):** รองรับ Google AI Studio (Gemini 2.5 Flash), Groq, OpenRouter, OpenAI และ Custom Endpoint
- **Dual Engine Selection:** เลือกโมเดลที่ถนัดแยกตามงาน (เช่น โมเดลที่ตอบแชทเก่งสำหรับ Coach และโมเดลที่อ่านภาพเก่งสำหรับ Vision Scanner)
- **Safe Hardware Keystore:** API Key ถูกเข้ารหัสด้วย AES-256-GCM ผ่าน Hardware Keystore ในเครื่อง ไม่ถูกส่งออกสู่คลาวด์ภายนอก

### 4. 📦 Standalone Signed OTA Data Updates & Server Meta Sync
- **ECDSA P-256 Signature:** แพ็กเกจข้อมูลเกมผ่านการตรวจสอบลายเซ็นดิจิทัลและ SHA-256 Checksum ก่อนบันทึกลง SQLite เสมอ ป้องกันการดัดแปลงข้อมูล
- **Auto Rollback Snapshot:** สำรองฐานข้อมูลเดิมอัตโนมัติก่อนติดตั้งแพทช์ใหม่ สามารถกดกู้คืนย้อนกลับได้ทันทีใน 1 วินาที
- **Live CN Diamond+ Meta:** ซิงค์ข้อมูลอัตราชนะ (Win Rate), อัตราเลือก (Pick Rate), อัตราแบน (Ban Rate) และ Tier Rank สดๆ จากเซิร์ฟเวอร์ทางการของ Tencent

### 5. 🛡️ Play Store & Riot Games Compliance
- **Zero AccessibilityService:** ไม่มี Background Keylogging, Gesture Injection หรือ Hooking ใดๆ ที่ผิดกฎ Riot Anti-Cheat
- **Zero Firebase:** ไร้การเก็บข้อมูล Telemetry ส่วนตัวที่ไม่จำเป็น
- **Explicit MediaProjection:** ระบบสแกนจอทำงานเฉพาะเมื่อผู้ใช้กดยืนยันให้สิทธิ์ด้วยตนเองเท่านั้น

---

## 🛠️ โครงสร้างโปรเจกต์ (Structure)

```text
RiftWise/
├── app/                  # Native Android App (Kotlin 2.2, Jetpack Compose M3, Room, Moshi, Coroutines)
│   ├── src/main/java/    # Clean Architecture (ai, capture, data, domain, overlay, ui)
│   └── src/main/res/     # Resources, Adaptive Icons (Modern Retro Vector), Fonts
├── data-pack/            # ข้อมูลแพตช์เกมและไอคอนสำหรับ OTA (ECDSA Signed)
│   ├── core/             # Core game data (champions, items, runes, spells, patches)
│   └── wrai/             # Signed OTA bundle (manifest.json, patch_pack.json)
├── tools/                # Python & Bash Automation Tools (Standalone OTA sync, validator, patch watch)
└── .github/workflows/    # CI/CD Workflows (Android CI, Release Signed APK, Daily Stats, Patch Watch)
```

---
