## ข้อ 5 การแบ่งอาร์เรย์ตามค่า k
## 1. คำอธิบายแนวคิดและ Pseudocode
อัลกอริทึมที่ 1 : Recursive Partition

แนวคิด

ใช้ตัวชี้สองตำแหน่ง (left และ right) เพื่อตรวจสอบสมาชิกในอาร์เรย์ หากสมาชิกด้านซ้ายมีค่าน้อยกว่าหรือเท่ากับ k จะเลื่อนตัวชี้ left หากสมาชิกด้านขวามีค่ามากกว่า k จะเลื่อนตัวชี้ right และเมื่อพบสมาชิกที่อยู่ผิดฝั่ง จะทำการสลับข้อมูล จากนั้นเรียกเมธอดแบบเวียนเกิดกับช่วงที่เหลือ

Pseudocode

Function partitionRecursive(a, k, left, right)

    If left >= right
        Return

    If a[left] <= k
        partitionRecursive(a, k, left + 1, right)

    Else if a[right] > k
        partitionRecursive(a, k, left, right - 1)

    Else
        Swap a[left] and a[right]
        partitionRecursive(a, k, left + 1, right - 1)
อัลกอริทึมที่ 2 : Iterative Partition

แนวคิด

ใช้หลักการเดียวกับ Recursive Partition แต่ใช้ลูป while แทนการเรียกเมธอดแบบเวียนเกิด ทำให้ไม่ต้องใช้ Call Stack และทำงานได้รวดเร็วกับข้อมูลขนาดใหญ่

Pseudocode

Function partitionIterative(a, k)

    left = 0
    right = length - 1

    While left < right

        While left < right and a[left] <= k
            left++

        While left < right and a[right] > k
            right--

        If left < right
            Swap a[left] and a[right]
            left++
            right--
อัลกอริทึมที่ 3 : Sorting-Based Algorithm

แนวคิด

ทำการเรียงลำดับอาร์เรย์ก่อน เมื่อเรียงเสร็จ สมาชิกที่มีค่าน้อยกว่าหรือเท่ากับ k จะอยู่ด้านหน้า และสมาชิกที่มีค่ามากกว่า k จะอยู่ด้านหลังโดยอัตโนมัติ วิธีนี้เข้าใจง่าย แต่ใช้เวลามากกว่าวิธี Partition

Pseudocode

Function partitionBySorting(a, k)

    Sort array a

    Return

## 2. โปรแกรมภาษา Java
public class PartitionArray {

    // Recursive Partition
    static void partitionRecursive(int[] a, int k, int left, int right) {

        if (left >= right)
            return;

        if (a[left] <= k) {
            partitionRecursive(a, k, left + 1, right);
        }

        else if (a[right] > k) {
            partitionRecursive(a, k, left, right - 1);
        }

        else {

            int temp = a[left];
            a[left] = a[right];
            a[right] = temp;

            partitionRecursive(a, k, left + 1, right - 1);
        }
    }

    // Iterative Partition
    static void partitionIterative(int[] a, int k) {

        int left = 0;
        int right = a.length - 1;

        while (left < right) {

            while (left < right && a[left] <= k)
                left++;

            while (left < right && a[right] > k)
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

    // Sorting-Based Algorithm
    static void partitionBySorting(int[] a, int k) {

        java.util.Arrays.sort(a);
    }
}

## 3. การวิเคราะห์ประสิทธิภาพ (Complexity Analysis)

| อัลกอริทึม              | Time Complexity | Space Complexity | In-place                    |
| ----------------------- | --------------- | ---------------- | --------------------------- |
| Recursive Partition     | O(n)            | O(n)             | ใช่                         |
| Iterative Partition     | O(n)            | O(1)             | ใช่                         |
| Sorting-Based Algorithm | O(n log n)      | O(1)*            | ไม่ใช่วิธี Partition โดยตรง |


เหตุผลที่การเรียงลำดับอาจทำให้โปรแกรมช้ากว่าที่จำเป็น

การเรียงลำดับข้อมูลทั้งหมดใช้เวลา O(n log n) ในขณะที่โจทย์ต้องการเพียงแบ่งสมาชิกที่มีค่าน้อยกว่าหรือเท่ากับ k ให้อยู่ด้านหน้า และสมาชิกที่มีค่ามากกว่า k ให้อยู่ด้านหลังเท่านั้น ดังนั้นการเรียงลำดับทั้งหมดจึงเป็นการทำงานเกินความจำเป็น และใช้เวลามากกว่าวิธี Recursive Partition หรือ Iterative Partition ซึ่งใช้เวลาเพียง O(n)

ความสัมพันธ์กับขั้นตอน Partition ใน Quick Sort

อัลกอริทึม Recursive Partition และ Iterative Partition ใช้หลักการเดียวกับขั้นตอน Partition ในอัลกอริทึม Quick Sort คือการแบ่งข้อมูลออกเป็นสองส่วน โดยอาศัยค่าที่ใช้เป็นเกณฑ์ (k) เพื่อแยกสมาชิกที่มีค่าน้อยกว่าหรือเท่ากับ k ออกจากสมาชิกที่มีค่ามากกว่า k โดยไม่จำเป็นต้องเรียงลำดับข้อมูลภายในแต่ละกลุ่ม

การทำงานแบบ In-place
Recursive Partition สามารถทำงานแบบ In-place ได้ เพราะสลับข้อมูลภายในอาร์เรย์เดิมโดยไม่ต้องสร้างอาร์เรย์ใหม่
Iterative Partition สามารถทำงานแบบ In-place ได้เช่นกัน และใช้หน่วยความจำน้อยกว่าเพราะไม่ใช้ Call Stack
Sorting-Based Algorithm ใช้วิธีเรียงลำดับทั้งอาร์เรย์ ซึ่งไม่ใช่วิธี Partition โดยตรง และมีค่า Time Complexity สูงกว่า

## 4. Base Case และ Recursive Case

Base Case

เมื่อ left >= right หมายความว่าตัวชี้ทั้งสองตำแหน่งพบกันหรือผ่านกันแล้ว การแบ่งอาร์เรย์เสร็จสมบูรณ์ จึงหยุดการทำงาน

Recursive Case

หากสมาชิกด้านซ้ายมีค่าน้อยกว่าหรือเท่ากับ k จะเลื่อน left หากสมาชิกด้านขวามีค่ามากกว่า k จะเลื่อน right แต่หากพบสมาชิกที่อยู่ผิดฝั่ง จะทำการสลับข้อมูล แล้วเรียกเมธอดแบบเวียนเกิดต่อกับช่วงข้อมูลที่เหลือ

## 5. สรุป

ทั้ง Recursive Partition และ Iterative Partition มี Time Complexity เท่ากันคือ O(n) และสามารถทำงานแบบ In-place ได้ จึงเหมาะสำหรับการแบ่งอาร์เรย์ตามค่า k มากที่สุด ส่วน Sorting-Based Algorithm แม้จะทำให้สมาชิกที่มีค่าน้อยกว่าหรือเท่ากับ k อยู่ด้านหน้าได้เช่นกัน แต่ต้องเสียเวลาในการเรียงลำดับข้อมูลทั้งหมด ทำให้มี Time Complexity เป็น O(n log n) และช้ากว่าวิธี Partition ที่ออกแบบมาเฉพาะสำหรับปัญหานี้