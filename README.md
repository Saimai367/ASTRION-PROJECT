# Astrion 🚀

A **space roleplay mod** for Minecraft (Java Edition, **NeoForge**).

> เวอร์ชันแรกเริ่มจาก *ระบบจรวด + ดินแดนอวกาศ* — ยิงจรวดแล้วเทเลพอร์ตขึ้นไปอวกาศ แล้วกลับลงมาได้

- **Minecraft:** 1.21.1
- **Mod loader:** NeoForge (21.1.x)
- **Java:** 21

---

## ระบบที่มีตอนนี้ (v0.1.0)

### จรวด (Rocket)
ไอเทมชื่อ `astrion:rocket` อยู่ในแท็บ Creative "Tools & Utilities"

- **คลิกขวาบนพื้นโลก** → ยิงขึ้น **ดินแดนอวกาศ** (`astrion:space`) พร้อมสร้างแท่นกระจกรองรับไม่ให้ตกลงเหว
- **คลิกขวาในอวกาศ** → กลับลงมาที่ผิวโลก (Overworld) ตรงพิกัดเดิม
- มีเสียงจุดจรวด + คูลดาวน์ 2 วินาที

### ดินแดนอวกาศ (Space Dimension)
มิติว่างเปล่า (void) ท้องฟ้าแบบ The End เห็นดาวเต็มฟ้า เวลาหยุดนิ่งตอนกลางคืน — เหมาะกับการสร้างสถานีอวกาศ/ฐานบนดาวสำหรับ roleplay

---

## โครงสร้างโปรเจกต์

```
src/main/java/com/astrion/
├── Astrion.java              # entrypoint หลัก (@Mod)
├── item/RocketItem.java      # ลอจิกจรวด (เทเลพอร์ต + สร้างแท่น)
├── registry/ModItems.java    # ลงทะเบียนไอเทม (DeferredRegister)
└── world/ModDimensions.java  # key ของมิติอวกาศ

src/main/resources/
├── META-INF/neoforge.mods.toml     # metadata ของมอด
├── assets/astrion/                 # โมเดล, เทกซ์เจอร์, ภาษา (en_us, th_th)
└── data/astrion/
    ├── dimension/space.json        # นิยามมิติอวกาศ (flat void)
    └── dimension_type/space.json   # คุณสมบัติมิติ (ท้องฟ้า/เวลา/แสง)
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

ธีม/ฟีเจอร์ที่อยากได้ ดูแนวจากมอดเหล่านี้:

1. [Perihelie – Seamless Space Exploration](https://www.curseforge.com/minecraft/mc-mods/perihelie-seamless-space-exploration) — เดินทางอวกาศไร้รอยต่อ
2. [HBM Continuum – Space Flight](https://www.curseforge.com/minecraft/mc-mods/hbm-continuum-space-flight) — ระบบจรวด/การบินอวกาศเชิงลึก
3. [Deep Space (Unofficial Port)](https://www.curseforge.com/minecraft/mc-mods/deep-space-unofficial-port) — ดาว/อวกาศลึก
4. [Create: Aeronautics – Space Explorations](https://www.curseforge.com/minecraft/modpacks/create-aeronautics-space-explorations) — ยานจาก Create
5. [Create: Creating Space](https://www.curseforge.com/minecraft/mc-mods/create-creating-space) — อวกาศสาย Create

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
