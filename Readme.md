# Lab 3.3 FizzBuzz

งานกลุ่มวิชา CP353004 Software Engineering ฝึก Configuration Management และ TDD ด้วย Git, Java และ JUnit

โปรแกรมที่ทีมจะพัฒนาต้องพิมพ์ผลทีละบรรทัดจาก 1 ถึง 100 โดยเลขที่หาร 3 ลงตัวให้พิมพ์ `Fizz` เลขที่หาร 5 ลงตัวให้พิมพ์ `Buzz` เลขที่หารทั้ง 3 และ 5 ลงตัวให้พิมพ์ `FizzBuzz` และเลขอื่นให้พิมพ์เลขเดิม

## เปิดโปรเจกต์ Maven

ติดตั้ง JDK 21 และ Maven แล้วเปิดไฟล์ `Project/pom.xml` ใน IDE เพื่อ import เป็น Maven project ตั้ง Project SDK เป็น JDK 21

- `Project/src/main/java/lab3/` สำหรับโค้ด Java
- `Project/src/main/resources/` สำหรับไฟล์ที่โปรแกรมใช้
- `Project/src/test/java/lab3/` สำหรับ JUnit tests
- `Project/src/test/resources/` สำหรับไฟล์ที่ tests ใช้

Maven ใช้ JUnit 5 ตามที่กำหนดไว้ใน `pom.xml` รันคำสั่งนี้จากโฟลเดอร์หลักของ repo

```powershell
mvn -f Project/pom.xml test
```

## Git workflow ของทีม

ทีมใช้แนวคิดแยก branch จากภาพ GitFlow ตามขอบเขตของ Lab 3.3 โดยมี `main` เป็น branch รวมงาน สมาชิกสร้าง branch ของตัวเองจาก `main` และเปิด Pull Request เข้า `main` โดยตรง สำหรับงาน Lab นี้จึงไม่ต้องมี branch `develop`, `release` หรือ `hotfix`

PR กฎ Fizz และ Buzz เปิดและ merge ได้ตามลำดับที่งานพร้อม เมื่อทั้งสองกฎอยู่บน `main` แล้ว ผู้รับผิดชอบ FizzBuzz จะนำ `main` ล่าสุดเข้า branch ของตัวเอง เชื่อมกฎ ทดสอบโปรแกรมรวม แล้วเปิด PR เป็นคนสุดท้าย ทีมใช้ merge commit เพื่อเก็บประวัติ TDD ของแต่ละคน

ดูหน้าที่และลำดับการรวมงานใน [TeamWorkflow.md](AboutMyTeam/TeamWorkflow.md)
