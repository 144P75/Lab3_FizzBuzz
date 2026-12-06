# Lab3_FizzBuzz

โปรแกรม FizzBuzz ภาษา Java แสดงตัวเลข 1–100 พัฒนาด้วยกระบวนการ **Test-Driven Development (TDD)** และทดสอบด้วย **JUnit 5**
จัดทำขึ้นสำหรับรายวิชา CP353004 Software Engineering ภาคการศึกษา 2/2569 — Lab#3 Configuration Management using Git

---

## เงื่อนไขของโปรแกรม

| ข้อ | เงื่อนไข | ผลลัพธ์ | ตัวอย่าง |
|---|---|---|---|
| 1 | เป็นผลคูณของ 3 | `Fizz` | 3, 6, 9, 99 |
| 2 | เป็นผลคูณของ 5 | `Buzz` | 5, 10, 20, 100 |
| 3 | เป็นผลคูณของทั้ง 3 และ 5 | `FizzBuzz` | 15, 30, 45, 90 |
| – | ไม่เข้าเงื่อนไขใด | ตัวเลขนั้น | 1, 2, 4, 7 |

---

## โครงสร้างโปรเจกต์

```
Lab3_FizzBuzz/
├── .gitignore                      # ไฟล์ที่ไม่ต้องการให้ Git ติดตาม (.idea/, .vscode/, target/, *.class)
├── README.md                       # เอกสารอธิบายโปรเจกต์ (ไฟล์นี้)
├── AboutMyTeam/
│   └── TeamWorkflow.md             # ข้อมูลสมาชิกและกระบวนการทำงานร่วมกันของทีม
└── Project/                        # Maven project ของโปรแกรม FizzBuzz
    ├── .gitignore                  # ไฟล์ที่ไม่ต้องการให้ Git ติดตามภายใน Project
    ├── pom.xml                     # การตั้งค่า Maven: Java 21, JUnit 5.11.4, Surefire 3.5.2
    └── src/
        ├── main/java/
        │   └── FizzBuzz.java       # Source code หลัก
        └── test/java/
            └── FizzBuzzTest.java   # Unit test (JUnit 5)
```

### รายละเอียดคลาส `FizzBuzz`

| เมธอด | หน้าที่ | ผู้รับผิดชอบ |
|---|---|---|
| `public static String fizz(int n)` | คืนค่า `"Fizz"` เมื่อ `n` เป็นผลคูณของ 3 นอกนั้นคืนตัวเลข | มุกดา |
| `public static String buzz(int n)` | คืนค่า `"Buzz"` เมื่อ `n` เป็นผลคูณของ 5 นอกนั้นคืนตัวเลข | พรีมภัทร |
| `public static String fizzBuzz(int n)` | คืนค่า `"FizzBuzz"` เมื่อ `n` เป็นผลคูณของทั้ง 3 และ 5 | ศุภวัทน์ |
---

## เทคโนโลยีที่ใช้

| เครื่องมือ | เวอร์ชัน | หน้าที่ |
|---|---|---|
| Java (JDK) | 21 ขึ้นไป | ภาษาที่ใช้พัฒนา |
| Maven | – | จัดการโปรเจกต์และ dependency |
| JUnit Jupiter | 5.11.4 | Unit testing |
| Git / GitHub | – | Version control และทำงานร่วมกัน |

---

## วิธีติดตั้งและรันโปรเจกต์

### 1. Clone repository
```bash
git clone https://github.com/144P75/Lab3_FizzBuzz.git
cd Lab3_FizzBuzz
```

### 2. เปิดโปรเจกต์
- **VS Code:** ติดตั้ง *Extension Pack for Java* แล้วเปิดโฟลเดอร์ `Project/`
- **IntelliJ IDEA:** `File → Open` แล้วเลือกโฟลเดอร์ `Project/` (IntelliJ จะอ่าน `pom.xml` ให้อัตโนมัติ)

### 3. รัน Unit test
- **VS Code:** เปิดแถบ **Testing** (ไอคอนขวดทดลอง) แล้วกด ▶️ Run Tests
- **IntelliJ IDEA:** คลิกขวาที่ `FizzBuzzTest.java` แล้วเลือก **Run 'FizzBuzzTest'**
- **Command line** (ต้องติดตั้ง Maven):
  ```bash
  cd Project
  mvn test
  ```

---

## กระบวนการพัฒนา (TDD)

สมาชิกแต่ละคนพัฒนาเงื่อนไขของตนเองครบทั้ง 3 ขั้นตอน และ Commit แยกแต่ละขั้นเพื่อให้ตรวจสอบย้อนหลังได้

| ขั้นตอน | สิ่งที่ทำ | ผลการทดสอบ |
|---|---|---|
| **RED** | เขียน Unit test ของเงื่อนไขก่อนเขียนโค้ด |  ไม่ผ่าน |
| **GREEN** | เขียนโค้ดน้อยที่สุดที่ทำให้ test ผ่าน |  ผ่าน |
| **REFACTOR** | ปรับปรุงโค้ดและ test ให้อ่านง่าย โดยพฤติกรรมไม่เปลี่ยน |  ยังผ่านทั้งหมด |

---

## การทำงานร่วมกันด้วย Git

| Branch | ผู้รับผิดชอบ | งาน |
|---|---|---|
| `main` | ทุกคน | เก็บงานที่ผ่านการทดสอบแล้ว |
| `mukda_5981` | นางสาวมุกดา บุญประจันทร์ |  Fizz |
| `preemphat_5949` | นางพรีมภัทร ภาวัฒนวคุณ |  Buzz |
| `suphawat_6042` | นายศุภวัทน์ แสนเรียน |  FizzBuzz |

ขั้นตอนการรวมงาน
1. `git pull origin main` ก่อนเริ่มงานทุกครั้ง
2. พัฒนาและ Commit บน Branch ของตนเอง แล้ว Push ขึ้น GitHub
3. เปิด Pull Request เข้า `main` เมื่อ test ผ่านทั้งหมด
4. หากเกิด Conflict ให้แก้ไขร่วมกันในทีม และรัน test ซ้ำก่อน Merge

รายละเอียดสมาชิกและกระบวนการทำงานเพิ่มเติม: [AboutMyTeam/TeamWorkflow.md](AboutMyTeam/TeamWorkflow.md)
