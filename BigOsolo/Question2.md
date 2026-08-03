## ข้อ 2 การตรวจสอบ Palindrome
## 1. คำอธิบายแนวคิดและ Pseudocode

ก่อนตรวจสอบ จะทำการ Pre-processing กับสตริง โดยลบช่องว่าง เครื่องหมายวรรคตอน และแปลงตัวอักษรทั้งหมดให้เป็นตัวพิมพ์เล็ก เพื่อให้การตรวจสอบถูกต้องตามเงื่อนไขของโจทย์

อัลกอริทึมที่ 1 : Reverse and Compare

แนวคิด

สร้างสตริงที่กลับลำดับจากสตริงเดิม แล้วนำมาเปรียบเทียบกับสตริงต้นฉบับ หากเหมือนกันแสดงว่าเป็น Palindrome

Pseudocode
Function isPalindromeByReverse(s)

    cleaned = cleanString(s)

    reversed = reverse(cleaned)

    Return cleaned == reversed

อัลกอริทึมที่ 2 : Recursive Two-Pointer

แนวคิด

ใช้ตัวชี้สองตำแหน่งคือด้านซ้ายและด้านขวา เปรียบเทียบตัวอักษรทีละคู่ หากเหมือนกันให้เรียกเมธอดซ้ำเข้าหาตรงกลาง หากต่างกันให้คืนค่า false ทันที

Pseudocode
Function isPalindromeRecursive(s, left, right)

    If left >= right
        Return true

    If s[left] != s[right]
        Return false

    Return isPalindromeRecursive(s, left + 1, right - 1)

## 2. โปรแกรมภาษา Java

public class PalindromeCheck {

    private static String cleanString(String s) {
        return s.replaceAll("[^a-zA-Z]", "").toLowerCase();
    }

    // อัลกอริทึมที่ 1 : Reverse and Compare
    static boolean isPalindromeByReverse(String s) {

        String cleaned = cleanString(s);

        String reversed =
                new StringBuilder(cleaned).reverse().toString();

        return cleaned.equals(reversed);
    }

    // อัลกอริทึมที่ 2 : Recursive Two-Pointer
    static boolean isPalindromeRecursive(String s,
                                         int left,
                                         int right) {

        if (left >= right)
            return true;

        if (s.charAt(left) != s.charAt(right))
            return false;

        return isPalindromeRecursive(
                s,
                left + 1,
                right - 1);
    }

    static boolean checkPalindromeRec(String s) {

        String cleaned = cleanString(s);

        return isPalindromeRecursive(
                cleaned,
                0,
                cleaned.length() - 1);
    }

    public static void main(String[] args) {

        String text = "A man, a plan, a canal: Panama";

        System.out.println("Reverse : "
                + isPalindromeByReverse(text));

        System.out.println("Recursive : "
                + checkPalindromeRec(text));
    }
}

## 3. การวิเคราะห์ประสิทธิภาพ (Complexity Analysis)

| ประเด็น             | Reverse and Compare             | Recursive Two-Pointer        |
| ------------------- | ------------------------------- | ---------------------------- |
| กรณีเป็น Palindrome | ตรวจสอบครบทุกตัวอักษร           | ตรวจสอบครบทุกคู่จนถึงตรงกลาง |
| กรณีตัวแรกไม่ตรงกัน | ต้องกลับสตริงก่อนจึงเปรียบเทียบ | หยุดทำงานได้ทันที            |
| Best-case Time      | O(n)                            | O(1)                         |
| Worst-case Time     | O(n)                            | O(n)                         |
| Space Complexity    | O(n)                            | O(n)                         |

ความสามารถในการหยุดทำงานก่อนครบทุกตัวอักษร
Reverse and Compare ต้องสร้างสตริงย้อนกลับทั้งหมดก่อน จึงไม่สามารถหยุดการทำงานได้ก่อน
Recursive Two-Pointer หากพบว่าตัวอักษรคู่แรกไม่ตรงกัน จะคืนค่า false ทันที ทำให้ประหยัดเวลาในกรณีที่ข้อมูลไม่เป็น Palindrome

## 4. Base Case และ Recursive Case

Base Case

หาก left >= right แสดงว่าตรวจสอบถึงตรงกลางของสตริงแล้ว ให้คืนค่า true
หากตัวอักษรด้านซ้ายและด้านขวาไม่ตรงกัน ให้คืนค่า false

Recursive Case

หากตัวอักษรทั้งสองด้านตรงกัน ให้เรียกเมธอดแบบเวียนเกิด โดยเลื่อน left ไปทางขวา 1 ตำแหน่ง และ right ไปทางซ้าย 1 ตำแหน่ง

## 5. สรุป

อัลกอริทึม Reverse and Compare เข้าใจง่ายและเหมาะสำหรับผู้เริ่มต้น แต่ต้องสร้างสตริงใหม่ก่อนเปรียบเทียบทุกครั้ง จึงไม่สามารถหยุดการทำงานได้ก่อน

อัลกอริทึม Recursive Two-Pointer มีประสิทธิภาพดีกว่าในกรณีที่ข้อมูลไม่เป็น Palindrome เพราะสามารถหยุดการทำงานได้ทันทีเมื่อพบตัวอักษรที่ไม่ตรงกัน แม้ว่าจะใช้หน่วยความจำของ Call Stack เพิ่มขึ้นก็ตาม