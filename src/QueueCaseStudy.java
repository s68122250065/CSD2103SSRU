import java.util.LinkedList;
import java.util.Queue;

public class QueueCaseStudy {
    public static void main(String[] args) {

        Queue<String> queue = new LinkedList<>();

        queue.add("P001");
        queue.add("P002");
        queue.add("P003");
        queue.add("P004");
        queue.add("P005");

        System.out.println("Patients Served:");
        for (int i = 0; i < 2; i++) {
            if (!queue.isEmpty()) {
                System.out.println(queue.remove());
            } else {
                System.out.println("Queue is empty.");
            }
        }

        queue.add("P006");
        queue.add("P007");

        System.out.println("\nNext Patient:");
        System.out.println(queue.peek());

        System.out.println("\nNumber of Waiting Patients:");
        System.out.println(queue.size());

        System.out.println("\nQueue Status:");
        System.out.println(queue);
    }
}

//Queue ใช้หลักการ FIFO (First In, First Out) 
//หมายถึง คนที่เข้าคิวก่อน จะได้รับบริการก่อน เช่น ผู้ป่วย P001 และ P002 เข้าคิวก่อน 
//จึงถูกเรียกออกจากคิวก่อน ส่วน P006 และ P007 ที่มาทีหลัง จะต้องรอต่อท้ายคิว