public class ArrayCaseStudy {
    public static void main(String[] args) {

        int[] scores = {6, 8, 4, 9, 7, 5, 10, 3, 8, 2};

        int sum = 0;
        int max = scores[0];
        int min = scores[0];
        int pass = 0;

        // Calculate total, maximum, minimum, and count students with score >= 7
        for (int i = 0; i < scores.length; i++) {

            sum = sum + scores[i];

            if (scores[i] > max) {
                max = scores[i];
            }

            if (scores[i] < min) {
                min = scores[i];
            }

            if (scores[i] >= 7) {
                pass++;
            }
        }

        double average = (double) sum / scores.length;

        System.out.println("Total score = " + sum);
        System.out.println("Average score = " + average);
        System.out.println("Highest score = " + max);
        System.out.println("Lowest score = " + min);
        System.out.println("Students with score > 7 = " + pass);

        System.out.println("Students who need more review:");
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] < 5) {
                System.out.println("Student " + (i + 1) + " : " + scores[i]);
            }
        }
    }
}