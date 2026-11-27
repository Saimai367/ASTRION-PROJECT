# Astrion 🚀

A **space roleplay mod** for Minecraft (Java Edition, **NeoForge**).

> เวอร์ชันแรกเริ่มจาก *ระบบจรวด + ดินแดนอวกาศ* — ยิงจรวดแล้วเทเลพอร์ตขึ้นไปอวกาศ แล้วกลับลงมาได้

- **Minecraft:** 1.21.1
- **Mod loader:** NeoForge (21.1.x)
- **Java:** 21
- **สร้างบน:** [Ad Astra](https://modrinth.com/mod/ad-astra) — Astrion เป็น addon เลเยอร์ roleplay/ธีมไทยทับบนมัน

---

## ต้องมี (Dependencies)

Astrion **ทำงานได้เองโดยไม่ต้องมี dependency** (ฟอนต์ไทย, หน้าเข้าเกม, ระบบลดแลค ใช้ได้เลย)
แต่ถ้าอยากใช้ **มิติอวกาศ/จรวดจริง** ให้ลง **Ad Astra** เพิ่ม (เป็น optional dependency):

| มอด | หน้าที่ | จำเป็นไหม |
|-----|---------|-----------|
| **Ad Astra** (`adastra`) 1.21.1-1.16.26+ | จรวด, ดาว 5 ดวง, ออกซิเจน, ชุดอวกาศ, มิติ orbit | optional (ต้องมีถ้าจะใช้จรวด/อวกาศ) |
| **Resourceful Lib / Config**, **Botarium** (หรือ **Common Storage Lib**) | ไลบรารีของ Ad Astra | ตามที่ Ad Astra ต้องการ |

> - เล่นจริงผ่าน launcher (CurseForge/Modrinth/Prism) → ลง Ad Astra แล้ว launcher โหลดไลบรารีให้อัตโนมัติ
> - ถ้าไม่ลง Ad Astra → Astrion ยังโหลดได้ปกติ แค่จรวดจะเตือนว่า "ไม่มีมิติอวกาศ" แทนที่จะ crash
> - Astrion **คอมไพล์ด้วย NeoForge อย่างเดียว** (ไม่ผูก compile กับ Ad Astra) build จึงเสถียร

---

## ระบบที่มีตอนนี้ (v0.1.0)

### สถานีหลัก (Spawn Station) 🏠
มิติของเราเอง `astrion:spawn` — พื้นสถานีลอยกลางอวกาศ (ท้องฟ้าดาวแบบ End) ที่ผู้เล่น **เกิดตอนเข้าครั้งแรก** และเป็น **จุดเกิดถาวร** (ตายแล้วกลับมาที่นี่ ไม่ใช่ Overworld)

- ปรับใน `config/astrion-common.toml` หมวด `[spawn]` → `spawnInStation` (เปิด/ปิด)
- โค้ด: `event/SpawnEvents` (teleport ตอน login ครั้งแรก + `setRespawnPosition`)
- ข้อมูลมิติ: `data/astrion/dimension/spawn.json` + `dimension_type/spawn.json`

### มิติอวกาศ (ดาว/orbit) — ใช้ของ Ad Astra 🪐
สำหรับดาวและวงโคจร Astrion ใช้มิติของ Ad Astra เช่น `ad_astra:earth_orbit`, `ad_astra:moon_orbit` ฯลฯ รวมถึงดาวต่าง ๆ (Moon/Mars/Venus/Mercury/Glacio)

### จรวด (Rocket) — ทางลัดเสริม
ไอเทมชื่อ `astrion:rocket` อยู่ในแท็บ Creative "Tools & Utilities" (ทางลัดเทเลพอร์ตสำหรับ roleplay/เทส — ส่วนจรวดจริงใช้ของ Ad Astra)

- **คลิกขวาบนพื้นโลก** → ยิงขึ้น **orbit ของ Ad Astra** (`ad_astra:earth_orbit`) พร้อมสร้างแท่นกระจกรองรับไม่ให้ตกลงเหว
- **คลิกขวาในอวกาศ** → กลับลงมาที่ผิวโลก (Overworld) ตรงพิกัดเดิม
- มีเสียงจุดจรวด + คูลดาวน์ 2 วินาที

### หน้าเข้าเกม (Title Screen) 🖥️
เมนูหลักธีมอวกาศแบบกำหนดเอง — พื้นหลัง starfield + ดาวเคราะห์, โลโก้ **ASTRION** ฟอนต์ Kanit, คำโปรยไทยฟอนต์ Prompt พร้อมปุ่มเมนูครบ (Singleplayer / Multiplayer / Mods / Options / Language / Quit)

- โค้ดฝั่ง client อยู่ใน `com.astrion.client/` — `ClientEvents` สลับหน้า vanilla เป็น `AstrionTitleScreen` ตอนเมนูจะเปิด
- พื้นหลัง: `assets/astrion/textures/gui/title_background.png` (512×288)
- ถ้าอยากใช้เมนู vanilla เดิม ลบ/คอมเมนต์ `ClientEvents.onScreenOpening` ออก

### HUD อวกาศ 🛰️
แสดงข้อมูลบนจอมุมซ้ายบนด้วยฟอนต์ไทย — ชื่อมิติที่อยู่ (รองรับชื่อดาว/วงโคจรของ Ad Astra เช่น "วงโคจรโลก", "ดาวอังคาร") + พิกัด X/Y/Z

- ซ่อนอัตโนมัติเมื่อเปิด F3 หรือซ่อน GUI
- ปรับได้ใน `config/astrion-client.toml` (เปิด/ปิด HUD, แสดงพิกัดหรือไม่)
- โค้ด: `client/AstrionHud`, `client/ClientModBusEvents`, `config/AstrionClientConfig`
- self-contained: อ่านแค่ข้อมูลผู้เล่น vanilla + เทียบชื่อมิติด้วย string id (ไม่ผูกกับคลาส Ad Astra)

### ลิมิตการเรนเดอร์ผู้เล่น (Crowd Optimization) 👥
ลดแลค **ฝั่งเครื่องเล่น (FPS)** ตอนคนเยอะ — เรนเดอร์เฉพาะผู้เล่นที่ใกล้สุด N คน ภายในระยะที่กำหนด (แนวเดียวกับ SaiMai Optimization แต่ทำ native บน NeoForge ไม่ใช้ mixin)

- ปรับใน `config/astrion-client.toml` หมวด `[render]`: เปิด/ปิด, จำนวนผู้เล่นสูงสุด (`maxVisiblePlayers`), ระยะ (`playerRenderDistance`)
- ดีฟอลต์ **ปิดไว้** — เปิดเมื่อเล่นเซิร์ฟคนเยอะ
- โค้ด: `client/PlayerRenderLimiter` (ใช้ `RenderPlayerEvent.Pre` ตัดการเรนเดอร์ผู้เล่นที่ไกล/เกินจำนวน)
- หมายเหตุ: ส่วน Figura/Emotes/Stickman ของ SaiMai เป็นของฝั่ง Fabric ใช้บน NeoForge ไม่ได้

### ระบบลดแลค (Anti-Lag / Clearlag) 🧹
ลดแลคฝั่งเซิร์ฟเวอร์ (TPS) โดยเคลียร์ของหล่น/orbs ที่กองสะสม — เหมาะกับเซิร์ฟ roleplay

- **คำสั่ง** `/astrion clearlag` (ต้อง op / permission level 2) เคลียร์ทันที + บอกจำนวนที่เคลียร์
- **auto-clear** ตามเวลา (ดีฟอลต์ทุก 10 นาที) พร้อมเตือนล่วงหน้า 10 วินาที
- ปรับได้ใน `config/astrion-common.toml`: เปิด/ปิด auto, ช่วงเวลา, เวลาเตือน, เคลียร์เฉพาะไอเทม/รวม XP orbs
- โค้ด: `config/AstrionConfig`, `command/ClearLagCommand`, `event/ServerEvents`

> หมายเหตุ: ระบบนี้ช่วย **แลคเซิร์ฟเวอร์ (TPS)** จากเอนทิตีกองเยอะ ส่วนแลค **FPS ฝั่งเครื่องเล่น** แนะนำใช้ Sodium/Embeddium ควบคู่

---

## โครงสร้างโปรเจกต์

```
src/main/java/com/astrion/
├── Astrion.java              # entrypoint หลัก (@Mod)
├── item/RocketItem.java      # ลอจิกจรวด (เทเลพอร์ต + สร้างแท่น)
├── registry/ModItems.java    # ลงทะเบียนไอเทม (DeferredRegister)
├── world/ModDimensions.java  # key ของมิติ Ad Astra ที่เราอ้างถึง (ad_astra:earth_orbit)
└── client/                   # AstrionTitleScreen, ClientEvents (หน้าเข้าเกม)

src/main/resources/
├── META-INF/neoforge.mods.toml     # metadata + dependency บน Ad Astra
└── assets/astrion/                 # ฟอนต์, เทกซ์เจอร์, โมเดล, ภาษา (en_us, th_th)
```

---

## build / รันทดสอบ

> ⚠️ ก่อน build ครั้งแรก เช็กเวอร์ชันล่าสุดของ NeoForge (21.1.x) ที่
> https://projects.neoforged.net/neoforged/neoforge แล้วแก้ `neo_version` ใน `gradle.properties`
> และยืนยันเวอร์ชันปลั๊กอิน `net.neoforged.moddev` ใน `build.gradle`

```bash
# build เป็นไฟล์ .jar (อยู่ใน build/libs/)
./gradlew build

# รัน client เพื่อทดสอบในเกม (NeoForge โหลดให้อัตโนมัติ)
./gradlew runClient

# รัน server
./gradlew runServer
```

ไฟล์ mod ที่ build เสร็จจะอยู่ที่ `build/libs/astrion-0.1.0.jar`
นำไปวางในโฟลเดอร์ `mods/` ของ Minecraft ที่ติดตั้ง **NeoForge 21.1.x** ไว้

---

## ฟอนต์ภาษาไทย (Prompt + Kanit)

มอดแพ็กฟอนต์ไทย **Prompt** และ **Kanit** (ของ Cadson Demak, ลิขสิทธิ์ OFL-1.1) ไว้เป็น TTF — ไม่ต้องลงเพิ่ม

```
assets/astrion/font/
├── ttf/prompt_regular.ttf   prompt_semibold.ttf
├── ttf/kanit_regular.ttf    kanit_semibold.ttf
├── prompt.json / prompt_semibold.json   → font id: astrion:prompt / astrion:prompt_semibold
└── kanit.json  / kanit_semibold.json    → font id: astrion:kanit  / astrion:kanit_semibold

assets/minecraft/font/default.json       → override ฟอนต์หลักทั้งเกมเป็น Prompt (ไทยอ่านง่าย)
```

- **ฟอนต์หลักทั้งเกม** = Prompt (ไฟล์ `assets/minecraft/font/default.json`) ภาษาไทย/อังกฤษจะเรนเดอร์ด้วย Prompt ส่วนสัญลักษณ์ที่ Prompt ไม่มีจะ fallback ไปฟอนต์ vanilla
- **เรียกใช้เฉพาะจุด** เช่นหัวข้อ ใช้ `Component` กับฟอนต์ `astrion:kanit_semibold` ได้:
  ```java
  Component.literal("สถานีอวกาศ").withStyle(s -> s.withFont(ResourceLocation.parse("astrion:kanit_semibold")));
  ```
- **ปรับขนาด/ตำแหน่ง**: แก้ `size` / `shift` / `oversample` ในไฟล์ json ของฟอนต์ให้พอดีกับ UI (ค่าเริ่มต้น size 11, oversample 4)
- ถ้าอยากให้เกมใช้ฟอนต์ vanilla ตามเดิม ลบไฟล์ `assets/minecraft/font/default.json` ออก (ฟอนต์ `astrion:*` ยังเรียกใช้ได้อยู่)

> หมายเหตุ: เครื่อง Minecraft เรนเดอร์ TTF แบบไม่มี text-shaping เต็มรูปแบบ สระ/วรรณยุกต์ไทยซ้อนได้เพราะเป็น glyph แบบ zero-width — ถ้าตำแหน่งเพี้ยนให้ปรับ `shift`
> ไฟล์ลิขสิทธิ์ OFL อยู่ใน `licenses/` และแพ็กในมอดที่ `assets/astrion/licenses/`

---

## มอดอ้างอิง (แนวทาง/แรงบันดาลใจ)

ธีม/ฟีเจอร์ที่อยากได้ ดูแนวจากมอดเหล่านี้ (ดูการแมปเข้าแต่ละเฟสได้ใน [`ROADMAP.md`](ROADMAP.md)):

1. [Space Studios (modpack)](https://www.curseforge.com/minecraft/modpacks/space-studios) — สโคปรวม survival+roleplay อวกาศ
2. [Create: Creating Space](https://www.curseforge.com/minecraft/mc-mods/create-creating-space) — สร้างยาน/จรวดสาย Create
3. [Deep Space (Unofficial Port)](https://www.curseforge.com/minecraft/mc-mods/deep-space-unofficial-port) — ดาว/มิติอวกาศลึก

---

## แผนระบบถัดไป (ideas)

- [ ] ดาวเคราะห์แยกหลายดวง (ดาวแดง/ดาวน้ำแข็ง) แต่ละดวงมี biome ของตัวเอง
- [ ] ชุดอวกาศ (space suit) + ระบบออกซิเจน
- [ ] แท่นปล่อยจรวด (Launch Pad block) แทนการคลิกไอเทม
- [ ] แรงโน้มถ่วงต่ำในอวกาศ
- [ ] สถานีอวกาศ / โครงสร้างสำเร็จรูป

## License

- โค้ด/แอสเซตของมอด: **MIT** (ดู `LICENSE`)
- ฟอนต์ Prompt & Kanit: **SIL Open Font License 1.1** © Cadson Demak (ดู `licenses/OFL-Prompt.txt`, `licenses/OFL-Kanit.txt`)
