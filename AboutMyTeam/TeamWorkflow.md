# วิธีทำงานกลุ่ม Lab 3.3 — FizzBuzz

## ใครแก้ไฟล์ไหน

โค้ดอยู่ใน `Project/src/main/java/lab3/` และ tests อยู่ใน `Project/src/test/java/lab3/` ทุกคลาสใช้ package `lab3`

| รหัสนักศึกษา | สมาชิก | Branch | งานที่ต้องส่งใน PR |
| --- | --- | --- | --- |
| 673380278-9 | ปวริศช์ ประมวล | `Pavarit_2789` | `FizzRule.java` และ `FizzRuleTest.java` ให้ `FizzRule.matches(int)` คืน `true` เมื่อหาร 3 ลงตัว ตัวอย่าง `3, 6, 15` และคืน `false` สำหรับ `1, 5, 100` |
| 673380293-3 | นายศิระพัทธ์ วงศ์วิวัฒน์เสรี | `Siraphat_2933` | `BuzzRule.java` และ `BuzzRuleTest.java` ให้ `BuzzRule.matches(int)` คืน `true` เมื่อหาร 5 ลงตัว ตัวอย่าง `5, 10, 15` และคืน `false` สำหรับ `1, 3, 99` |
| 673380273-9 | ธีรเมธ สายคำ | `Theeramet_2739` | `FizzBuzz.java` และ `FizzBuzzTest.java` ให้ `FizzBuzz.format(int)` ใช้กฎสองตัวเพื่อคืน `"FizzBuzz"`, `"Fizz"`, `"Buzz"` หรือเลขเดิม และให้ `main` พิมพ์ผล 1–100 ทีละบรรทัด ทดสอบอย่างน้อย `1, 3, 5, 15` และตรวจผลที่พิมพ์ครบ 100 บรรทัด |

ทุกคนคัดลอกข้อมูลจาก `Startfile.txt` ของ Lab 3.1 มาใส่ใน `AboutMyTeam/<ชื่อ branch>/About_Author.md` ของตัวเอง แล้วส่งไฟล์นี้พร้อมโค้ดและ tests

**ปวริศช์ดูแล `Project/pom.xml` และ `AboutMyTeam/TeamWorkflow.md` คนเดียว** ถ้าต้องแก้ Maven หรือเอกสาร ให้แจ้งปวริศช์พร้อมรายละเอียดหรือ error สมาชิกแต่ละคนทำเฉพาะไฟล์ของตัวเองตามตาราง

## เริ่มงานบน branch ของตัวเอง

1. ตอบรับคำเชิญ Collaborator บน GitHub และ clone repo ทีม
2. ทุกคนสร้าง branch ของตัวเองจาก main ล่าสุดหลัง clone ใน PowerShell ที่โฟลเดอร์ repo ให้รันชุดนี้ พิมพ์ชื่อ branch ตามตาราง แล้วตรวจชื่อ branch ก่อนเริ่มแก้ไฟล์

   ```powershell
   $branch = Read-Host 'ชื่อ branch ของคุณ'
   git fetch origin
   git switch --no-track -c $branch origin/main
   git branch --show-current
   ```

3. ใช้ JDK 21 กับ Maven ทีมตั้ง JUnit ไว้ใน `Project/pom.xml` แล้ว ตรวจว่า Maven ใช้ Java 21 ด้วย `mvn -v` แล้วรัน tests จากโฟลเดอร์หลักของ repo

   ```powershell
   mvn -f Project/pom.xml test
   ```

4. ทำ TDD โดยเขียน test แล้วรันให้เห็นว่าล้มเพราะกฎยังไม่ทำงาน จากนั้นเพิ่มโค้ดให้ผ่านและรันซ้ำ เก็บ commits ของช่วงเขียน test และช่วงแก้ให้ผ่านไว้ในประวัติ

## เปิด Pull Request (PR)

1. รัน tests ให้ผ่านทั้งหมดและใช้ `git status --short` ตรวจไฟล์ ก่อน commit ให้ stage เฉพาะไฟล์ตามหน้าที่และ `About_Author.md` ของตัวเอง จากนั้นรัน `git push -u origin HEAD` ขณะที่อยู่บน branch ตัวเอง
2. เปิด repo ทีมบน GitHub ไปที่ **Pull requests → New pull request** เลือก **base = `main`** และ **compare = branch ของตัวเอง**
3. เปิด **Files changed** เพื่อตรวจว่ามีเฉพาะไฟล์ในขอบเขตของคุณ ตั้งชื่อ PR เช่น `Add Fizz rule`, `Add Buzz rule` หรือ `Integrate FizzBuzz and print 1–100` เขียนสั้น ๆ ว่าเพิ่มอะไร ทดสอบอะไร และ `mvn -f Project/pom.xml test` ได้ผลอย่างไร แล้วกด **Create pull request**
4. ส่งลิงก์ PR ให้ปวริศช์ตรวจ ถ้าต้องแก้ ให้ commit และ push เพิ่มบน branch เดิม GitHub จะอัปเดต PR เดิมให้

## ลำดับ merge

1. ปวริศช์ตรวจ PR **Fizz** และ **Buzz** แล้วรวมเข้า `main` ทีละ PR โดยใช้ **Create a merge commit** เพื่อเก็บประวัติ TDD
2. ระหว่างรอ ธีรเมธเตรียม `About_Author.md` และรายการกรณีทดสอบได้ เมื่อ Fizz และ Buzz อยู่บน `main` ครบแล้ว ให้เอา `main` ล่าสุดเข้า branch ตัวเอง ก่อนเชื่อมกฎและรัน tests

   ```powershell
   git switch Theeramet_2739
   git fetch origin
   git merge origin/main
   ```

3. ธีรเมธเปิด PR **FizzBuzz** หลัง tests ผ่าน ปวริศช์ตรวจและ merge เป็น PR สุดท้าย จากนั้นทีมรัน tests บน `main` และตรวจผลที่พิมพ์ตั้งแต่ 1 ถึง 100
4. ถ้า Git แจ้ง conflict ให้เจ้าของ branch แจ้งปวริศช์และช่วยกันแก้ไฟล์ที่ชน จากนั้นรัน tests ใหม่ก่อน push
