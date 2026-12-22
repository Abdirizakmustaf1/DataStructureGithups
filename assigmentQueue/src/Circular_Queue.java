import java.util.Scanner;

public class Circular_Queue {

    static int[] queue;
    static int front = 0;
    static int rear = 0;
    static int count = 0;

    static boolean isEmpty() {
        return count == 0;
    }

    static boolean isFull() {
        return count == queue.length;
    }

    static void enqueue(int value) {
        if (isFull()) {
            System.out.println("Error: Queue is full");
        } else if (search(value)) {
            System.out.println("Error: Duplicate value");
        } else {
            queue[rear] = value;
            rear = (rear + 1) % queue.length;
            count++;
            System.out.println("Inserted");
        }
    }

    static void dequeue() {
        if (isEmpty()) {
            System.out.println("Error: Queue is empty");
        } else {
            System.out.println("Removed: " + queue[front]);
            front = (front + 1) % queue.length;
            count--;
        }
    }

    static void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
        } else {
            for (int i = 0; i < count; i++) {
                System.out.print(queue[(front + i) % queue.length] + " ");
            }
            System.out.println();
        }
    }

    static boolean search(int value) {
        for (int i = 0; i < count; i++) {
            if (queue[(front + i) % queue.length] == value) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter capacity: ");
        queue = new int[input.nextInt()];

        int choice = 0;

        while (choice != 5) {
            System.out.println("1.Insert  2.Delete  3.Display  4.Search  5.Exit");
            System.out.print("Choose: ");
            choice = input.nextInt();

            if (choice == 1) {
                System.out.print("Enter value: ");
                enqueue(input.nextInt());
            } else if (choice == 2) {
                dequeue();
            } else if (choice == 3) {
                display();
            } else if (choice == 4) {
                System.out.print("Enter value to search: ");
                if (search(input.nextInt())) {
                    System.out.println("Found");
                } else {
                    System.out.println("Not found");
                }
            }
        }
    }
}