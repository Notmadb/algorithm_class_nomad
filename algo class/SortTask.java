
import java.util.Arrays;

public class SortTask {

   
    static void bubbleSort(int[] arr) {
        int n = arr.length;

        System.out.println("Bubble Sort:");

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            System.out.println("Pass " + (i + 1) + ": "
                    + Arrays.toString(arr));

            if (!swapped) {
                break;
            }
        }

        System.out.println("Sorted: " + Arrays.toString(arr));
    }

    static void insertionSort(int[] arr) {
        System.out.println("\nInsertion Sort:");

        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;

            System.out.println("Pass " + i + ": "
                    + Arrays.toString(arr));
        }

        System.out.println("Sorted: " + Arrays.toString(arr));
    }


    static void selectionSort(int[] arr) {
        System.out.println("\nSelection Sort:");

        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;

            System.out.println("Pass " + (i + 1) + ": "
                    + Arrays.toString(arr));
        }

        System.out.println("Sorted: " + Arrays.toString(arr));
    }

    public static void main(String[] args) {

        int[] original = {64, 34, 25, 12, 22};


        int[] bubbleArray = Arrays.copyOf(original, original.length);
        int[] insertionArray = Arrays.copyOf(original, original.length);
        int[] selectionArray = Arrays.copyOf(original, original.length);

        bubbleSort(bubbleArray);

        insertionSort(insertionArray);

        selectionSort(selectionArray);


        int[] sortedArray = {1, 2, 3, 4, 5};

        System.out.println("\nBubble Sort on already sorted array:");
        bubbleSort(sortedArray);
    }
}
