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
