## ข้อ 1: การกลับลำดับสตริง (String Reversal)

### 1. คำอธิบายแนวคิดและ Pseudocode

## อัลกอริทึมที่ 1: Recursive Algorithm
แบ่งปัญหาโดยแยกตัวอักษรตัวแรกออก แล้วเรียกตัวเอง (Recursive) กับสตริงส่วนที่เหลือ จากนั้นนำตัวอักษรแรกไปต่อท้ายสุด

Function reverseRecursive(s)
    If s is empty OR length of s == 1 Then Return s
    Return reverseRecursive(substring(s, 1 to end)) + s[0]

## อัลกอริทึมที่ 2: Iterative Algorithm
ใช้ลูปวนอ่านตัวอักษรจากตำแหน่งสุดท้าย (length - 1) ถอยหลังมายังตำแหน่งที่ 0 แล้วนำมาต่อกันใน StringBuilder เพื่อประสิทธิภาพ

Function reverseIterative(s)
    Create StringBuilder sb
    For i from s.length - 1 down to 0
        sb.append(s[i])
    Return sb.toString()

##  2. โปรแกรมภาษา Java

public class StringReversal {
    // วิธีที่ 1: Recursive
    static String reverseRecursive(String s) {
        if (s == null || s.length() <= 1) return s; // Base case
        return reverseRecursive(s.substring(1)) + s.charAt(0); // Recursive case
    }
    
    // วิธีที่ 2: Iterative
    static String reverseIterative(String s) {
        if (s == null) return s;
        StringBuilder sb = new StringBuilder();
        for (int i = s.length() - 1; i >= 0; i--) {
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }
}

## 3. การวิเคราะห์ประสิทธิภาพ (Complexity Analysis)

| ประเด็นวิเคราะห์      | Recursive Algorithm                                            | Iterative Algorithm         |
| --------------------- | -------------------------------------------------------------- | --------------------------- |
| จำนวนครั้งที่ประมวลผล | n ครั้ง (n = ความยาวสตริง)                                     | n ครั้ง                     |
| Time Complexity       | O(n²) เพราะการต่อ String ด้วย `+` จะสร้างออบเจ็กต์ใหม่ทุกครั้ง | O(n) เมื่อใช้ StringBuilder |
| Space Complexity      | O(n) จาก Call Stack                                            | O(n) จาก StringBuilder      |


ผลกระทบจากการต่อสตริงด้วย (+)

ในภาษา Java การใช้เครื่องหมาย + กับ String จะสร้างออบเจ็กต์ใหม่ทุกครั้ง เนื่องจาก String เป็น Immutable ทำให้เสียเวลาในการคัดลอกข้อมูลเดิม ส่งผลให้เวลาในการทำงานรวมเป็น O(n²)

ความแตกต่างระหว่าง String และ StringBuilder
String เป็น Immutable ไม่สามารถแก้ไขค่าเดิมได้ เมื่อมีการต่อข้อความจะสร้างออบเจ็กต์ใหม่ทุกครั้ง
StringBuilder เป็น Mutable สามารถเพิ่มข้อความลงในออบเจ็กต์เดิมได้ จึงทำงานได้รวดเร็วกว่าและเหมาะสำหรับการต่อข้อความจำนวนมาก

## 4. Base Case และ Recursive Case

Base Case

หากสตริงเป็น null หรือมีความยาวน้อยกว่าหรือเท่ากับ 1 เมธอดจะคืนค่าสตริงเดิมทันที เพราะไม่จำเป็นต้องกลับลำดับ

Recursive Case

เรียกเมธอด reverseRecursive() กับสตริงที่ตัดตัวอักษรตัวแรกออก แล้วนำตัวอักษรตัวแรกมาต่อท้ายของผลลัพธ์ที่ได้จากการเรียกเมธอดแบบเวียนเกิด

## 5. สรุป

Recursive Algorithm เหมาะสำหรับการศึกษาหลักการของ Recursion และมีโค้ดที่สั้น เข้าใจง่าย แต่ใช้หน่วยความจำของ Call Stack และอาจเกิด StackOverflowError เมื่อสตริงมีขนาดใหญ่มาก

Iterative Algorithm ที่ใช้ StringBuilder เหมาะสำหรับการใช้งานจริงมากกว่า เพราะไม่ใช้ Call Stack และมี Time Complexity เพียง O(n) จึงสามารถรองรับสตริงขนาดใหญ่ได้อย่างมีประสิทธิภาพ