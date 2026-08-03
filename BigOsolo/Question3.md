## ข้อ 3 การเปรียบเทียบจำนวนสระและพยัญชนะ
## 1. คำอธิบายแนวคิดและ Pseudocode
อัลกอริทึมที่ 1 : Recursive Counting

แนวคิด

ตรวจสอบตัวอักษรทีละตัวด้วยการเรียกเมธอดแบบเวียนเกิด (Recursion) หากเป็นตัวอักษรภาษาอังกฤษจะนับว่าเป็นสระหรือพยัญชนะ แล้วส่งค่าตัวนับไปยังการเรียกครั้งถัดไปจนกว่าจะครบทุกตัวอักษร

Pseudocode
Function countRecursive(s, index, vowels, consonants)

    If index == length of s
        Return (vowels, consonants)

    ch = lowercase(s[index])

    If ch is a letter
        If ch is vowel
            vowels++
        Else
            consonants++

    Return countRecursive(s, index + 1, vowels, consonants)

อัลกอริทึมที่ 2 : Iterative Counting

แนวคิด

ใช้ลูปวนตรวจสอบตัวอักษรทุกตัวในสตริง หากเป็นตัวอักษรภาษาอังกฤษจะตรวจสอบว่าเป็นสระหรือพยัญชนะ แล้วเพิ่มตัวนับตามประเภทของตัวอักษร

Pseudocode
Function hasMoreVowelsIterative(s)

    vowels = 0
    consonants = 0

    For each character ch in s

        Convert ch to lowercase

        If ch is a letter

            If ch is vowel
                vowels++

            Else
                consonants++

    Return vowels > consonants

## 2. โปรแกรมภาษา Java

public class VowelConsonant {

    private static boolean isVowel(char c) {
        return "aeiou".indexOf(c) != -1;
    }

    // Recursive Counting
    static int[] countRecursive(String s, int index, int v, int c) {

        if (index == s.length())
            return new int[]{v, c};

        char ch = Character.toLowerCase(s.charAt(index));

        if (Character.isLetter(ch)) {

            if (isVowel(ch))
                v++;
            else
                c++;
        }

        return countRecursive(s, index + 1, v, c);
    }

    static boolean hasMoreVowelsRecursive(String s) {

        int[] counts = countRecursive(s, 0, 0, 0);

        return counts[0] > counts[1];
    }

    // Iterative Counting
    static boolean hasMoreVowelsIterative(String s) {

        int v = 0;
        int c = 0;

        for (char ch : s.toLowerCase().toCharArray()) {

            if (Character.isLetter(ch)) {

                if (isVowel(ch))
                    v++;
                else
                    c++;
            }
        }

        return v > c;
    }

    public static void main(String[] args) {

        String text = "education";

        System.out.println("Recursive : "
                + hasMoreVowelsRecursive(text));

        System.out.println("Iterative : "
                + hasMoreVowelsIterative(text));
    }
}

## 3. การวิเคราะห์ประสิทธิภาพ (Complexity Analysis)

| ประเด็น                       | Recursive Counting | Iterative Counting |
| ----------------------------- | ------------------ | ------------------ |
| Time Complexity               | O(n)               | O(n)               |
| Space Complexity              | O(n)               | O(1)               |
| จำนวน Recursive Calls         | n ครั้ง            | ไม่มี              |
| ความเสี่ยง StackOverflowError | มี                 | ไม่มี              |
| เหมาะกับข้อมูลขนาดใหญ่        | ไม่เหมาะ           | เหมาะ              |


จำนวน Recursive Calls

Recursive Algorithm จะเรียกเมธอดทั้งหมด n ครั้ง ตามจำนวนตัวอักษรในสตริง โดยแต่ละครั้งจะตรวจสอบตัวอักษรเพียง 1 ตัว ก่อนเรียกเมธอดถัดไป

ความเสี่ยงของ StackOverflowError

Recursive Algorithm ใช้ Call Stack ในการทำงาน หากสตริงมีความยาวมาก เช่น หลายหมื่นตัวอักษร อาจเกิด StackOverflowError ได้ ส่วน Iterative Algorithm ใช้เพียงลูป จึงไม่มีปัญหาดังกล่าว

ขนาดข้อมูลที่เหมาะสม
Recursive Counting เหมาะกับข้อมูลขนาดเล็กถึงปานกลาง เพราะโค้ดอ่านง่ายและแสดงหลักการของ Recursion ได้ชัดเจน
Iterative Counting เหมาะกับข้อมูลขนาดใหญ่ เนื่องจากใช้หน่วยความจำน้อยกว่าและไม่มีข้อจำกัดของ Call Stack

## 4. Base Case และ Recursive Case

Base Case

เมื่อ index == s.length() หมายถึงตรวจสอบครบทุกตัวอักษรแล้ว ให้คืนค่าจำนวนสระและพยัญชนะกลับไป

Recursive Case

ตรวจสอบตัวอักษรตำแหน่งปัจจุบัน หากเป็นสระหรือพยัญชนะให้เพิ่มตัวนับ จากนั้นเรียก countRecursive() เพื่อไปตรวจสอบตัวอักษรถัดไป

## 5. สรุป

Recursive Counting และ Iterative Counting มี Time Complexity เท่ากันคือ O(n) เนื่องจากต้องตรวจสอบตัวอักษรทุกตัวในสตริง อย่างไรก็ตาม Recursive Counting ใช้หน่วยความจำเพิ่มตามจำนวน Call Stack จึงมี Space Complexity เป็น O(n) และมีความเสี่ยงเกิด StackOverflowError เมื่อข้อมูลมีขนาดใหญ่มาก ขณะที่ Iterative Counting ใช้เพียงตัวแปรนับและลูป ทำให้มี Space Complexity เป็น O(1) และเหมาะสมกับการใช้งานจริงมากกว่า