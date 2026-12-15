public class Queuetask {

    int capacity = 3;
    int[] queue = new int[capacity];

    int front = 0;
    int rear = -1;
    int size = 0;


    void enqueue(int value) {
        if (size == capacity) {
            System.out.println("Overflow: Cannot enqueue " + value);
            return;
        }

        rear = (rear + 1) % capacity;
        queue[rear] = value;
        size++;
    }

    int dequeue() {
        if (size == 0) {
            System.out.println("Underflow: Queue is empty");
            return -1;
        }

        int value = queue[front];
        front = (front + 1) % capacity;
        size--;

        return value;
    }

    void display() {
        System.out.print("Queue (front -> rear): ");

        if (size == 0) {
            System.out.println("Empty");
            return;
        }

        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            System.out.print(queue[index] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {
        Queuetask q = new Queuetask();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.display();


        q.enqueue(40);
        q.display();


        System.out.println("Dequeued: " + q.dequeue());
        q.display();


        q.enqueue(40);
        q.display();


        System.out.println("Dequeued: " + q.dequeue());
        System.out.println("Dequeued: " + q.dequeue());
        System.out.println("Dequeued: " + q.dequeue());

        q.display();

   
        q.dequeue();
    }
}
