
public class Arraytask {

    static int[] arr = new int[10];
    static int n = 3;

    public static void display(String label) {
        System.out.print(label);

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

 
    public static void insertAtIndex(int index, int value) {

        if (n == arr.length) {
            System.out.println("Array is full");
            return;
        }

        if (index < 0 || index > n) {
            System.out.println("Invalid index");
            return;
        }

        for (int i = n; i > index; i--) {
            arr[i] = arr[i - 1];
        }

        arr[index] = value;
        n++;
    }


    public static int search(int value) {

        for (int i = 0; i < n; i++) {
            if (arr[i] == value) {
                return i;
            }
        }

        return -1;
    }


    public static void delete(int index) {

        if (index < 0 || index >= n) {
            System.out.println("Invalid index");
            return;
        }

        for (int i = index; i < n - 1; i++) {
            arr[i] = arr[i + 1];
        }

        n--;
    }


    public static void deleteByValue(int value) {

        int index = search(value);

        if (index == -1) {
            System.out.println(value + " not found");
        } else {
            delete(index);
        }
    }

    public static void main(String[] args) {

        
        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;

        display("Start: ");

    
        insertAtIndex(1, 15);
        display("Insert 15 at index 1: ");

        insertAtIndex(4, 40);
        display("Insert 40 at index 4: ");

       
        System.out.print("");
        insertAtIndex(9, 99);
        display("Insert 99 at index 9: ");

       
        deleteByValue(20);
        display("Delete 20: ");

        
        deleteByValue(77);
        display("Delete 77: ");
    }
}
