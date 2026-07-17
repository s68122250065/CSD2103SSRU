# ตอนที่ 1 ทบทวนคำสั่งพื้นฐาน Java
โจทย์ 1.1 คำสั่งแสดงผลข้อความในภาษา Java คืออะไร
ตอบ System.out.println();
ใช้สำหรับแสดงข้อความบนหน้าจอและขึ้นบรรทัดใหม่

โจทย์ 1.2 คำสั่งรับค่าจากแป้นพิมพ์โดยใช้ Scanner ต้อง import อะไร
ตอบ import java.util.Scanner;

โจทย์ 1.3 คำสั่งใดใช้ตรวจสอบเงื่อนไข
ตอบ if หรือ if-else

โจทย์ 1.4 คำสั่งใดใช้วนซ้ำเมื่อทราบจำนวนรอบแน่นอน
ตอบ for

โจทย์ 1.5 คำสั่งใดใช้วนซ้ำเมื่อยังไม่ทราบจำนวนรอบแน่นอน
ตอบ while

# ตอนที่ 2 วิเคราะห์โค้ด Java
คำสั่ง 
ให้นักศึกษาอ่านโค้ดต่อไปนี้ แล้วตอบคำถาม
 int sum = 0;

for (int i = 1; i <= 5; i++) {
    sum = sum + i;
}

System.out.println(sum);

คำถาม
โปรแกรมนี้วนซ้ำทั้งหมดกี่รอบ
ตอบ 5 รอบ

ค่าของตัวแปร sum หลังจบการทำงานคือเท่าใด
ตอบ 15

ผลลัพธ์ที่แสดงออกหน้าจอคืออะไร
ตอบ 15

โปรแกรมนี้ทำหน้าที่อะไร
ตอบ หาผลรวมของตัวเลขตั้งแต่ 1 ถึง 5 แล้วแสดงผลรวมออกทางหน้าจอ

# ตอนที่ 3 : เขียนโปรแกรมตรวจสอบเลขคู่หรือเลขคี่
คำสั่ง
ให้นักศึกษาเขียนโปรแกรม Java เพื่อรับตัวเลขจำนวนเต็ม 1 จำนวน แล้วตรวจสอบว่าเป็นเลขคู่หรือเลขคี่
เงื่อนไขของโปรแกรม
1.รับค่าตัวเลขจากผู้ใช้
2.ถ้าตัวเลขหารด้วย 2 ลงตัว ให้แสดงคำว่า Even number
3.ถ้าหารด้วย 2 ไม่ลงตัว ให้แสดงคำว่า Odd number

ตัวอย่างผลลัพธ์
Enter number: 8
Even number

Pseudocode
ให้นักศึกษาเขียน Pseudocode ก่อนเขียนโปรแกรม

เริ่มต้น
รับค่าตัวเลขจากผู้ใช้
ถ้าตัวเลขหาร 2 ลงตัว
    แสดง "Even number"
มิฉะนั้น
    แสดง "Odd number"
จบการทำงาน

Java Code
เขียนโค้ดของนักศึกษาที่นี่
import java.util.Scanner;

public class EvenOdd {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int number = sc.nextInt();

        if (number % 2 == 0) {
            System.out.println("Even number");
        } else {
            System.out.println("Odd number");
        }

        sc.close();
    }
}

# ตอนที่ 4 : เขียนโปรแกรมคำนวณคะแนนรวมและตัดสินผลผ่าน/ไม่ผ่าน
คำสั่ง

ให้นักศึกษาเขียนโปรแกรม Java เพื่อรับคะแนนกลางภาคและคะแนนปลายภาค จากนั้นคำนวณคะแนนรวม และตัดสินว่านักศึกษาผ่านหรือไม่ผ่าน

เงื่อนไขของโปรแกรม

รับคะแนนกลางภาค
รับคะแนนปลายภาค
คำนวณคะแนนรวม
ถ้าคะแนนรวมตั้งแต่ 50 คะแนนขึ้นไป ให้แสดงคำว่า Pass
ถ้าคะแนนรวมน้อยกว่า 50 คะแนน ให้แสดงคำว่า Fail

ตัวอย่างผลลัพธ์

Enter midterm score: 25
Enter final score: 30
Total score = 55
Pass

Pseudocode
เริ่มต้น
รับคะแนนกลางภาค
รับคะแนนปลายภาค
คำนวณคะแนนรวม = คะแนนกลางภาค + คะแนนปลายภาค
แสดงคะแนนรวม

ถ้าคะแนนรวมมากกว่าหรือเท่ากับ 50
    แสดง "Pass"
มิฉะนั้น
    แสดง "Fail"

จบการทำงาน

Java Code

import java.util.Scanner;

public class PassFail {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter midterm score: ");
        int midterm = sc.nextInt();

        System.out.print("Enter final score: ");
        int finalScore = sc.nextInt();

        int total = midterm + finalScore;

        System.out.println("Total score = " + total);

        if (total >= 50) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        sc.close();
    }
}

# ตอนที่ 5 : เขียนโปรแกรมหาค่ามากที่สุดจากตัวเลข 3 จำนวน
คำสั่ง

ให้นักศึกษาเขียนโปรแกรม Java เพื่อรับตัวเลขจำนวนเต็ม 3 จำนวน แล้วแสดงค่าที่มากที่สุด

เงื่อนไขของโปรแกรม
รับตัวเลขจำนวนเต็ม 3 จำนวน
เปรียบเทียบค่าทั้ง 3 จำนวน
แสดงค่าที่มากที่สุด
ตัวอย่างผลลัพธ์
Enter number 1: 12
Enter number 2: 25
Enter number 3: 9
Maximum number = 25

Pseudocode

เริ่มต้น
รับตัวเลขตัวที่ 1
รับตัวเลขตัวที่ 2
รับตัวเลขตัวที่ 3

กำหนดค่ามากที่สุดเป็นตัวเลขตัวที่ 1

ถ้าตัวเลขตัวที่ 2 มากกว่าค่ามากที่สุด
    กำหนดค่ามากที่สุดเป็นตัวเลขตัวที่ 2

ถ้าตัวเลขตัวที่ 3 มากกว่าค่ามากที่สุด
    กำหนดค่ามากที่สุดเป็นตัวเลขตัวที่ 3

แสดงค่ามากที่สุด
จบการทำงาน

Java Code

import java.util.Scanner;

public class MaximumNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number 1: ");
        int num1 = sc.nextInt();

        System.out.print("Enter number 2: ");
        int num2 = sc.nextInt();

        System.out.print("Enter number 3: ");
        int num3 = sc.nextInt();

        int max = num1;

        if (num2 > max) {
            max = num2;
        }

        if (num3 > max) {
            max = num3;
        }

        System.out.println("Maximum number = " + max);

        sc.close();
    }
}

# ตอนที่ 6 : ทบทวน Array
คำสั่ง

ให้นักศึกษาเขียนโปรแกรม Java เพื่อรับคะแนนของนักศึกษา 5 คน เก็บไว้ใน Array แล้วคำนวณคะแนนรวมและค่าเฉลี่ย

เงื่อนไขของโปรแกรม
สร้าง Array สำหรับเก็บคะแนน 5 ค่า
รับคะแนนจากผู้ใช้ทีละคน
คำนวณคะแนนรวม
คำนวณค่าเฉลี่ย
แสดงคะแนนรวมและค่าเฉลี่ย
ตัวอย่างผลลัพธ์
Enter score 1: 70
Enter score 2: 80
Enter score 3: 65
Enter score 4: 90
Enter score 5: 75

Total score = 380
Average score = 76.0

Pseudocode

เริ่มต้น

สร้าง Array สำหรับเก็บคะแนน 5 คน
กำหนดผลรวม = 0

วนซ้ำตั้งแต่คนที่ 1 ถึงคนที่ 5
    รับคะแนน
    เก็บคะแนนลงใน Array
    นำคะแนนไปรวมกับผลรวม

คำนวณค่าเฉลี่ย = ผลรวม ÷ 5

แสดงผลรวม
แสดงค่าเฉลี่ย

จบการทำงาน

Java Code

import java.util.Scanner;

public class StudentScore {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] score = new int[5];
        int total = 0;
        double average;

        for (int i = 0; i < score.length; i++) {
            System.out.print("Enter score " + (i + 1) + ": ");
            score[i] = sc.nextInt();
            total += score[i];
        }

        average = (double) total / score.length;

        System.out.println("Total score = " + total);
        System.out.println("Average score = " + average);

        sc.close();
    }
}

# ตอนที่ 7 : ค้นหาข้อมูลใน Array
คำสั่ง

ให้นักศึกษาเขียนโปรแกรม Java เพื่อค้นหาชื่อในรายชื่อนักศึกษา 5 คน

เงื่อนไขของโปรแกรม
กำหนดรายชื่อนักศึกษา 5 คนไว้ใน Array
รับชื่อที่ต้องการค้นหาจากผู้ใช้
ตรวจสอบว่าชื่อนั้นมีอยู่ใน Array หรือไม่
ถ้าพบ ให้แสดงคำว่า Found
ถ้าไม่พบ ให้แสดงคำว่า Not Found
ตัวอย่างผลลัพธ์
Enter name to search: Somchai
Found

Pseudocode

เริ่มต้น

กำหนด Array เก็บรายชื่อนักศึกษา 5 คน
กำหนด found = false

รับชื่อที่ต้องการค้นหา

วนซ้ำตรวจสอบชื่อทุกคนใน Array
    ถ้าชื่อตรงกัน
        found = true
        หยุดการวนซ้ำ

ถ้า found เป็น true
    แสดง "Found"
มิฉะนั้น
    แสดง "Not Found"

จบการทำงาน

Java Code

import java.util.Scanner;

public class SearchName {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] names = {
            "Somchai",
            "Somsri",
            "Anan",
            "Kanya",
            "Narin"
        };

        System.out.print("Enter name to search: ");
        String search = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < names.length; i++) {
            if (search.equalsIgnoreCase(names[i])) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Found");
        } else {
            System.out.println("Not Found");
        }

        sc.close();
    }
}

# ตอนที่ 8 : เขียน Method เพื่อหาค่ามากที่สุด
คำสั่ง

ให้นักศึกษาเขียนโปรแกรม Java โดยสร้าง Method ชื่อ findMax เพื่อรับตัวเลข 2 จำนวน แล้วคืนค่าที่มากที่สุด

เงื่อนไขของโปรแกรม
สร้าง Method ชื่อ findMax
Method รับค่าจำนวนเต็ม 2 ค่า
Method คืนค่าจำนวนที่มากที่สุด
ใน main ให้รับค่าจากผู้ใช้ 2 จำนวน
เรียกใช้ Method และแสดงผลลัพธ์
ตัวอย่างผลลัพธ์
Enter number 1: 15
Enter number 2: 22
Maximum number = 22

่java code

import java.util.Scanner;

public class ReviewMethod {

    public static int findMax(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number 1: ");
        int num1 = sc.nextInt();

        System.out.print("Enter number 2: ");
        int num2 = sc.nextInt();

        int max = findMax(num1, num2);

        System.out.println("Maximum number = " + max);

        sc.close();
    }
}

# ตอนที่ 9 : Debug โปรแกรม
คำสั่ง

โปรแกรมต่อไปนี้มีข้อผิดพลาด ให้นักศึกษาหาข้อผิดพลาดและแก้ไขให้ถูกต้อง
public class DebugExample {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        for (int i = 0; i <= numbers.length; i++) {
            System.out.println(numbers[i]);
        }

    }

}

คำถาม
1. โปรแกรมนี้ผิดพลาดที่บรรทัดใด
ตอบ for (int i = 0; i <= numbers.length; i++)

2. เพราะเหตุใดจึงเกิดข้อผิดพลาด
ตอบเพราะใช้ <= numbers.length ทำให้รอบสุดท้าย i มีค่าเท่ากับ numbers.length ซึ่งเกินขอบเขตของ Array จึงเกิด ArrayIndexOutOfBoundsException

3. ควรแก้ไขอย่างไร
ตอบ เปลี่ยนจาก i <= numbers.length
เป็น i < numbers.length

โค้ดที่แก้ไขแล้ว

public class DebugExample {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }

    }

}

# ตอนที่ 10 : Mini Challenge (ตัวเลือกที่ 2)
คำสั่ง

ให้รับตัวเลขจำนวนเต็ม 10 จำนวน เก็บใน Array แล้วแสดงค่าต่ำสุดและค่าสูงสุด
Output ที่ต้องแสดง
Minimum number = ...
Maximum number = ...

java code

import java.util.Scanner;

public class MinMaxArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] number = new int[10];

        // รับข้อมูล
        for (int i = 0; i < number.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            number[i] = sc.nextInt();
        }

        // กำหนดค่าเริ่มต้น
        int min = number[0];
        int max = number[0];

        // หาค่าน้อยที่สุดและมากที่สุด
        for (int i = 1; i < number.length; i++) {

            if (number[i] < min) {
                min = number[i];
            }

            if (number[i] > max) {
                max = number[i];
            }

        }

        // แสดงผล
        System.out.println("Minimum number = " + min);
        System.out.println("Maximum number = " + max);

        sc.close();
    }
}

# ตอนที่ 11 : ใช้ GenAI ช่วยตรวจโค้ด
คำสั่ง

หลังจากเขียนโปรแกรมเสร็จ ให้นักศึกษาใช้ GenAI ช่วยตรวจสอบโค้ด 1 โปรแกรม แล้วตอบคำถามต่อไปนี้

Prompt ที่ใช้ถาม AI
ช่วยตรวจสอบโค้ด Java ต่อไปนี้ว่ามีข้อผิดพลาดหรือไม่ และอธิบายอย่างเข้าใจง่าย แต่ไม่ต้องเขียนโค้ดใหม่ทั้งหมด

คำถามวิเคราะห์

1. AI พบข้อผิดพลาดอะไรหรือไม่
ตอบ พบข้อผิดพลาด เช่น การใช้เงื่อนไขไม่ถูกต้อง การวนลูปเกินขนาดของ Array และแนะนำให้แก้ไขให้เหมาะสม

2. คำแนะนำของ AI ถูกต้องหรือไม่ เพราะเหตุใด
ตอบ ถูกต้อง เพราะ AI อธิบายสาเหตุของข้อผิดพลาดและแนะนำวิธีแก้ไขที่สามารถนำไปใช้ได้จริง

3. นักศึกษาแก้ไขโค้ดตาม AI หรือไม่
ตอบ แก้ไขตามคำแนะนำของ AI และทดลองรันโปรแกรมจนสามารถทำงานได้ถูกต้อง

4. นักศึกษาได้เรียนรู้อะไรจากการใช้ AI ตรวจโค้ด
ตอบ ได้เรียนรู้วิธีค้นหาข้อผิดพลาดของโปรแกรม เข้าใจการทำงานของโค้ดมากขึ้น และรู้วิธีแก้ไขข้อผิดพลาดด้วยตนเอง

5. มีข้อควรระวังอะไรในการใช้ AI ช่วยเขียนโปรแกรม
ตอบ ไม่ควรคัดลอกโค้ดจาก AI โดยไม่ตรวจสอบ ควรอ่านและทำความเข้าใจโค้ดทุกครั้ง รวมทั้งทดลองรันโปรแกรมก่อนนำไปใช้งาน

# Reflection หลังทำใบงาน
1. ส่วนใดของ Java ที่นักศึกษายังไม่มั่นใจมากที่สุด
ตอบ การสร้าง Method และการใช้งาน Array

2. โจทย์ข้อใดยากที่สุด เพราะเหตุใด
ตอบ ข้อ 10 เพราะต้องใช้ Array ร่วมกับการเปรียบเทียบข้อมูลเพื่อหาค่าต่ำสุดและค่าสูงสุด

3. การทบทวน Java ครั้งนี้ช่วยเตรียมตัวเรียน Algorithm อย่างไร
ตอบ ช่วยให้เข้าใจพื้นฐานการเขียนโปรแกรม เช่น ตัวแปร เงื่อนไข การวนซ้ำ Array และ Method ซึ่งเป็นพื้นฐานสำคัญของการเรียน Algorithm

4. นักศึกษาคิดว่า Java ส่วนใดสำคัญที่สุดต่อการเรียน Algorithm
ตอบ การใช้เงื่อนไข (if-else) การวนซ้ำ (for, while) และ Array เพราะเป็นพื้นฐานของการแก้ปัญหาด้วยอัลกอริทึม

5. นักศึกษาจะฝึกเพิ่มเติมเรื่องใดก่อนเรียนสัปดาห์ถัดไป
ตอบ จะฝึกการเขียนโปรแกรมโดยใช้ Array, Method และการแก้โจทย์เกี่ยวกับการวนซ้ำให้คล่องมากขึ้น