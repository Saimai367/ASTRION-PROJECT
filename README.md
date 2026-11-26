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

## แผนระบบถัดไป (ideas)

- [ ] ดาวเคราะห์แยกหลายดวง (ดาวแดง/ดาวน้ำแข็ง) แต่ละดวงมี biome ของตัวเอง
- [ ] ชุดอวกาศ (space suit) + ระบบออกซิเจน
- [ ] แท่นปล่อยจรวด (Launch Pad block) แทนการคลิกไอเทม
- [ ] แรงโน้มถ่วงต่ำในอวกาศ
- [ ] สถานีอวกาศ / โครงสร้างสำเร็จรูป

## License

MIT
