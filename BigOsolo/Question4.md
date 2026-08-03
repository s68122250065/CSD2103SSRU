## ข้อ 4 การจัดกลุ่มจำนวนคู่และจำนวนคี่
## 1. คำอธิบายแนวคิดและ Pseudocode
อัลกอริทึมที่ 1 : Recursive Two-Pointer

แนวคิด

ใช้ตัวชี้สองตำแหน่ง คือ left และ right เพื่อตรวจสอบสมาชิกในอาร์เรย์ หากด้านซ้ายเป็นจำนวนคู่จะเลื่อน left หากด้านขวาเป็นจำนวนคี่จะเลื่อน right และเมื่อพบว่าด้านซ้ายเป็นจำนวนคี่ ส่วนด้านขวาเป็นจำนวนคู่ จะทำการสลับข้อมูล จากนั้นเรียกเมธอดแบบเวียนเกิดกับช่วงที่เหลือ

Pseudocode

Function rearrangeRecursive(a, left, right)

    If left >= right
        Return

    If a[left] is even
        rearrangeRecursive(a, left + 1, right)

    Else if a[right] is odd
        rearrangeRecursive(a, left, right - 1)

    Else
        Swap a[left] and a[right]
        rearrangeRecursive(a, left + 1, right - 1)

อัลกอริทึมที่ 2 : Iterative Two-Pointer

แนวคิด

ใช้หลักการเดียวกับ Recursive Two-Pointer แต่เปลี่ยนจากการเรียกเมธอดซ้ำเป็นการใช้ลูป while ทำให้ไม่ต้องใช้ Call Stack และเหมาะกับข้อมูลขนาดใหญ่

Pseudocode

Function rearrangeTwoPointer(a)

    left = 0
    right = length - 1

    While left < right

        While left < right and a[left] is even
            left++

        While left < right and a[right] is odd
            right--

        If left < right
            Swap a[left] and a[right]
            left++
            right--
อัลกอริทึมที่ 3 : Extra Array

แนวคิด

สร้างอาร์เรย์ใหม่ จากนั้นนำจำนวนคู่ทั้งหมดใส่ก่อน แล้วจึงนำจำนวนคี่ใส่ต่อท้าย วิธีนี้สามารถรักษาลำดับเดิมของข้อมูลภายในแต่ละกลุ่มได้ (Stable Algorithm)

Pseudocode

Function rearrangeExtraArray(a)

    Create new array result

    For each number in a
        If number is even
            Add to result

    For each number in a
        If number is odd
            Add to result

    Return result

## 2. โปรแกรมภาษา Java
public class EvenOddGroup {

    // Recursive Two-Pointer
    static void rearrangeRecursive(int[] a, int left, int right) {

        if (left >= right)
            return;

        if (a[left] % 2 == 0) {
            rearrangeRecursive(a, left + 1, right);
        }

        else if (a[right] % 2 != 0) {
            rearrangeRecursive(a, left, right - 1);
        }

        else {
            int temp = a[left];
            a[left] = a[right];
            a[right] = temp;

            rearrangeRecursive(a, left + 1, right - 1);
        }
    }

    // Iterative Two-Pointer
    static void rearrangeTwoPointer(int[] a) {

        int left = 0;
        int right = a.length - 1;

        while (left < right) {

            while (left < right && a[left] % 2 == 0)
                left++;

            while (left < right && a[right] % 2 != 0)
                right--;

            if (left < right) {

                int temp = a[left];
                a[left] = a[right];
                a[right] = temp;

                left++;
                right--;
            }
        }
    }

    // Extra Array
    static int[] rearrangeExtraArray(int[] a) {

        int[] result = new int[a.length];

        int index = 0;

        for (int num : a)
            if (num % 2 == 0)
                result[index++] = num;

        for (int num : a)
            if (num % 2 != 0)
                result[index++] = num;

        return result;
    }
}

## 3. การวิเคราะห์ประสิทธิภาพ (Complexity Analysis)
| อัลกอริทึม            | Time Complexity | Space Complexity | Stable | In-place |
| --------------------- | --------------- | ---------------- | ------ | -------- |
| Recursive Two-Pointer | O(n)            | O(n)             | ไม่ใช่ | ใช่      |
| Iterative Two-Pointer | O(n)            | O(1)             | ไม่ใช่ | ใช่      |
| Extra Array           | O(n)            | O(n)             | ใช่    | ไม่ใช่   |


จำนวนครั้งของการสลับข้อมูล
Recursive Two-Pointer และ Iterative Two-Pointer จะสลับข้อมูลเฉพาะเมื่อพบว่าด้านซ้ายเป็นจำนวนคี่ และด้านขวาเป็นจำนวนคู่ ทำให้จำนวนครั้งของการสลับขึ้นอยู่กับตำแหน่งของข้อมูลในอาร์เรย์
Extra Array ไม่มีการสลับข้อมูล แต่เป็นการสร้างอาร์เรย์ใหม่และคัดลอกข้อมูลลงไป

การเปลี่ยนแปลงอาร์เรย์เดิม
Recursive Two-Pointer และ Iterative Two-Pointer จะเปลี่ยนแปลงข้อมูลในอาร์เรย์เดิม (In-place)
Extra Array จะไม่เปลี่ยนแปลงอาร์เรย์เดิม เพราะสร้างอาร์เรย์ใหม่สำหรับเก็บผลลัพธ์

ความเป็น Stable Algorithm
Recursive Two-Pointer และ Iterative Two-Pointer ไม่สามารถรักษาลำดับเดิมของสมาชิกภายในกลุ่มจำนวนคู่และจำนวนคี่ได้ จึงไม่เป็น Stable Algorithm
Extra Array เป็น Stable Algorithm เพราะนำสมาชิกลงในอาร์เรย์ใหม่ตามลำดับเดิม ทำให้ลำดับของจำนวนคู่และจำนวนคี่ภายในแต่ละกลุ่มไม่เปลี่ยนแปลง

## 4. Base Case และ Recursive Case

Base Case

เมื่อ left >= right หมายถึงตัวชี้ทั้งสองตำแหน่งพบกันหรือสลับกันแล้ว จึงสิ้นสุดการทำงานและคืนค่าทันที

Recursive Case

หากตำแหน่งด้านซ้ายเป็นจำนวนคู่ หรือด้านขวาเป็นจำนวนคี่ จะเลื่อนตัวชี้ไปยังตำแหน่งถัดไป แต่หากด้านซ้ายเป็นจำนวนคี่และด้านขวาเป็นจำนวนคู่ จะทำการสลับข้อมูล แล้วเรียกเมธอดแบบเวียนเกิดต่อกับช่วงข้อมูลที่เหลือ

## 5. สรุป

ทั้งสามอัลกอริทึมมี Time Complexity เท่ากันคือ O(n) แต่มีข้อแตกต่างด้านการใช้หน่วยความจำและการรักษาลำดับข้อมูล โดย Iterative Two-Pointer เหมาะสำหรับการใช้งานจริงมากที่สุด เพราะใช้ Space Complexity เพียง O(1) และทำงานแบบ In-place ส่วน Extra Array เหมาะเมื่อจำเป็นต้องรักษาลำดับเดิมของข้อมูล (Stable Algorithm) แม้ว่าจะต้องใช้หน่วยความจำเพิ่มเป็น O(n) ก็ตาม