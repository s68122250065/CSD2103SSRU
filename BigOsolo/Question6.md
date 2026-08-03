## ข้อ 6 การค้นหาคู่จำนวนที่มีผลรวมเท่ากับ k
## 1. คำอธิบายแนวคิดและ Pseudocode
อัลกอริทึมที่ 1 : Brute Force

แนวคิด

ตรวจสอบสมาชิกทุกคู่ที่เป็นไปได้ในอาร์เรย์ โดยใช้ลูปซ้อนกัน หากพบว่าผลรวมของสมาชิกสองตัวเท่ากับ k ให้คืนค่า true ทันที หากตรวจสอบครบทุกคู่แล้วยังไม่พบ ให้คืนค่า false

Pseudocode

Function findPairBruteForce(a, k)

    For i = 0 to length - 1
        For j = i + 1 to length - 1

            If a[i] + a[j] == k
                Return true

    Return false
อัลกอริทึมที่ 2 : Recursive Two-Pointer

แนวคิด

กำหนดตัวชี้สองตำแหน่ง คือ left และ right โดยเริ่มจากตำแหน่งแรกและตำแหน่งสุดท้ายของอาร์เรย์ หากผลรวมของสมาชิกทั้งสองน้อยกว่า k ให้เลื่อน left ไปทางขวา แต่หากผลรวมมากกว่า k ให้เลื่อน right มาทางซ้าย และเรียกเมธอดแบบเวียนเกิดจนกว่าจะพบคำตอบหรือจนตัวชี้ทั้งสองพบกัน

Pseudocode

Function findPairRecursive(a, k, left, right)

    If left >= right
        Return false

    sum = a[left] + a[right]

    If sum == k
        Return true

    If sum < k
        Return findPairRecursive(a, k, left + 1, right)

    Return findPairRecursive(a, k, left, right - 1)
อัลกอริทึมที่ 3 : Binary Search

แนวคิด

เลือกสมาชิกแต่ละตัวในอาร์เรย์เป็นค่าตัวแรก จากนั้นคำนวณค่าที่ต้องการ (k - a[i]) แล้วใช้ Binary Search ค้นหาค่านั้นในสมาชิกที่เหลือ หากพบให้คืนค่า true หากตรวจสอบครบทุกตัวแล้วยังไม่พบให้คืนค่า false

Pseudocode

Function findPairBinarySearch(a, k)

    For each element a[i]

        target = k - a[i]

        If BinarySearch(target)
            Return true

    Return false

## 2. โปรแกรมภาษา Java
public class PairSum {

    // Brute Force
    static boolean findPairBruteForce(int[] a, int k) {

        for (int i = 0; i < a.length; i++) {

            for (int j = i + 1; j < a.length; j++) {

                if (a[i] + a[j] == k)
                    return true;
            }
        }

        return false;
    }

    // Recursive Two-Pointer
    static boolean findPairRecursive(int[] a,
                                     int k,
                                     int left,
                                     int right) {

        if (left >= right)
            return false;

        int sum = a[left] + a[right];

        if (sum == k)
            return true;

        if (sum < k)
            return findPairRecursive(a, k, left + 1, right);

        return findPairRecursive(a, k, left, right - 1);
    }

    // Binary Search
    static boolean findPairBinarySearch(int[] a, int k) {

        for (int i = 0; i < a.length; i++) {

            int target = k - a[i];

            if (java.util.Arrays.binarySearch(
                    a,
                    i + 1,
                    a.length,
                    target) >= 0)
                return true;
        }

        return false;
    }
}

## 3. การวิเคราะห์ประสิทธิภาพ (Complexity Analysis)


| อัลกอริทึม            | แนวคิด                         | Time Complexity | Space Complexity |
| --------------------- | ------------------------------ | --------------- | ---------------- |
| Brute Force           | ตรวจสอบทุกคู่ที่เป็นไปได้      | O(n²)           | O(1)             |
| Recursive Two-Pointer | ลดขอบเขตการค้นหาทีละตำแหน่ง    | O(n)            | O(n)             |
| Binary Search         | ค้นหาค่าคู่สมของสมาชิกแต่ละตัว | O(n log n)      | O(1)             |

เหตุใด Two-Pointer จึงใช้ได้เมื่ออาร์เรย์เรียงลำดับแล้ว

Two-Pointer สามารถใช้ได้เมื่ออาร์เรย์เรียงลำดับแล้ว เพราะสามารถตัดสินใจได้ว่าควรเลื่อนตัวชี้ด้านซ้ายหรือด้านขวาจากค่าผลรวมของสมาชิกทั้งสอง หากผลรวมน้อยกว่า k จะเลื่อน left เพื่อให้ผลรวมเพิ่มขึ้น แต่หากผลรวมมากกว่า k จะเลื่อน right เพื่อลดค่าผลรวม ทำให้ค้นหาคำตอบได้อย่างมีประสิทธิภาพ

หากใช้อาร์เรย์ที่ยังไม่เรียงลำดับจะเกิดอะไรขึ้น

หากนำ Two-Pointer ไปใช้กับอาร์เรย์ที่ยังไม่เรียงลำดับ การเลื่อนตัวชี้จะไม่สามารถบอกได้ว่าผลรวมจะเพิ่มขึ้นหรือลดลง ทำให้มีโอกาสข้ามคำตอบที่ถูกต้องหรือให้ผลลัพธ์ผิดพลาด ดังนั้นควรเรียงลำดับอาร์เรย์ก่อน หรือใช้วิธีอื่น เช่น Hash Map แทน

## 4. Base Case และ Recursive Case

Base Case

เมื่อ left >= right หมายถึงตรวจสอบสมาชิกครบทุกคู่ที่เป็นไปได้แล้วแต่ไม่พบคู่ที่มีผลรวมเท่ากับ k จึงคืนค่า false

อีกกรณีหนึ่งคือเมื่อ a[left] + a[right] == k จะคืนค่า true ทันที

Recursive Case

หากผลรวมน้อยกว่า k จะเรียกเมธอดแบบเวียนเกิดโดยเพิ่มค่า left ขึ้น 1 ตำแหน่ง แต่หากผลรวมมากกว่า k จะลดค่า right ลง 1 ตำแหน่ง แล้วตรวจสอบต่อไปจนกว่าจะพบคำตอบหรือถึง Base Case

## 5. สรุป

ทั้งสามอัลกอริทึมสามารถใช้ค้นหาคู่จำนวนที่มีผลรวมเท่ากับ k ได้ แต่มีประสิทธิภาพแตกต่างกัน โดย Brute Force ใช้เวลา O(n²) เพราะต้องตรวจสอบทุกคู่ที่เป็นไปได้ ส่วน Binary Search ลดเวลาลงเหลือ O(n log n) ด้วยการค้นหาแบบทวิภาค และ Recursive Two-Pointer มีประสิทธิภาพดีที่สุดเมื่ออาร์เรย์เรียงลำดับแล้ว โดยใช้เวลาเพียง O(n) อย่างไรก็ตาม Recursive Two-Pointer ใช้หน่วยความจำเพิ่มจาก Call Stack ขณะที่ Binary Search และ Brute Force ใช้หน่วยความจำคงที่ ดังนั้น หากอาร์เรย์เรียงลำดับอยู่แล้ว วิธี Two-Pointer จะเหมาะสมที่สุดสำหรับการใช้งานจริง