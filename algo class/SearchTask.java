
public class SearchTask {

   
    static int linearSearch(int[] arr, int target) {
        int comparisons = 0;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;

            if (arr[i] == target) {
                System.out.println("Comparisons: " + comparisons);
                return i;
            }
        }

        System.out.println("Comparisons: " + comparisons);
        return -1;
    }


    static int binarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        int comparisons = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisons++;

            if (arr[mid] == target) {
                System.out.println("Comparisons: " + comparisons);
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Comparisons: " + comparisons);
        return -1;
    }
        public static void main(String[] args) {

   
        int[] linearArray = {34, 7, 23, 32, 5, 62};

        System.out.println("LINEAR SEARCH");

        int result1 = linearSearch(linearArray, 32);
        System.out.println("Target 32: Index " + result1);

        int result2 = linearSearch(linearArray, 99);
        System.out.println("Target 99: Index " + result2);


        int[] binaryArray = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};

        System.out.println("\nBINARY SEARCH");

        int result3 = binarySearch(binaryArray, 72);
        System.out.println("Target 72: Index " + result3);

        int result4 = binarySearch(binaryArray, 40);
        System.out.println("Target 40: Index " + result4);
    }
}


