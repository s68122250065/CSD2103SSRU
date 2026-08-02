public class LibrarySearch {

    static int binarySearchBook(int[] bookIds, int target) {
        int low = 0;
        int high = bookIds.length - 1;

        while (low <= high) {
            int middle = low + (high - low) / 2;

            System.out.println("Search -> low: " + low + ", high: " + high + ", middle: " + middle);

            if (bookIds[middle] == target) {
                return middle;
            }

            if (bookIds[middle] < target) {
                low = middle + 1; 
            } else {
                high = middle - 1; 
            }
        }

        return -1; 
    }

    public static void main(String[] args) {

        int[] bookIds = {1001, 1005, 1010, 1024, 1030, 1045, 1050};

        System.out.println("middle element (1024):");
        int result = binarySearchBook(bookIds, 1024);
        System.out.println("Result: " + result);

        System.out.println("first element (1001):");
        result = binarySearchBook(bookIds, 1001);
        System.out.println("Result: " + result);

        System.out.println("last element (1050):");
        result = binarySearchBook(bookIds, 1050);
        System.out.println("Result: " + result);

        System.out.println("non-existing element (9999):");
        result = binarySearchBook(bookIds, 9999);
        System.out.println("Result: " + result);
    }
}