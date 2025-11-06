package Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class QueueExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Integer> queue = new LinkedList<>();
        while (true) {
            System.out.println("\n1.Enqueue 2. Dequeue 3. Peek 4.Display 5. Exit");
            System.out.println("Enter choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter element to enqueue: ");
                    int val = sc.nextInt();
                    queue.add(val);
                    System.out.println(val + " added to queue ");
                    break;
                    case 2: 
                    if (!queue.isEmpty()) {
                        System.out.println(queue.poll() + " removed from queue");
                    } else {
                        System.out.println("Queue is empty!");
                    }
                    break;
                    case 3:
                    if (!queue.isEmpty()) {
                        System.out.println("Front element: " + queue.peek());
                    } else {
                        System.out.println("Queue is empty!");
                    }
                    break;
                    case 4:
                    System.out.println("Queue: " + queue);
                    break;
                    case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                System.out.println("Invalid choice!");
                sc.close();
            }
        }
    }
}
