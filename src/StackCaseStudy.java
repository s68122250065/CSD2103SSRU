import java.util.Stack;

public class StackCaseStudy {
    public static void main(String[] args) {

        Stack<String> stack = new Stack<>();

        stack.push("Type Data");
        stack.push("Type Structure");
        stack.push("Delete Structure");
        stack.push("Type Algorithm");
        stack.push("Type Java");

        System.out.println("Commands in Stack:");
        System.out.println(stack);

        System.out.println("\nUndo Commands:");

        for (int i = 0; i < 2; i++) {
            if (!stack.isEmpty()) {
                String undo = stack.pop();
                System.out.println(undo);
            } else {
                System.out.println("Stack is empty.");
            }
        }

        System.out.println("\nStack After Undo:");
        System.out.println(stack);

        System.out.println("\nLIFO Principle:");
        System.out.println("The last command added is removed first.");
    }
}

//Stack ใช้หลักการ LIFO (Last In, First Out) หมายถึง ข้อมูลที่ใส่เข้าไปล่าสุด จะถูกนำออกก่อน 
//เช่น ในระบบ Undo เมื่อผู้ใช้กด Undo ระบบจะยกเลิกคำสั่งล่าสุดก่อน แล้วจึงย้อนกลับไปคำสั่งก่อนหน้า