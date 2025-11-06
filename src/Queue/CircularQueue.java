package Queue;

import java.util.Scanner;

public class CircularQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = 5;
        int[] queue = new int[size];
        int front = -1, rear = -1;

        while (true) {
            System.out.println("\n1.Enqeueu 2.Dequeue 3.Display 4.Exit");
            System.out.println("Enter choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    if ((rear + 1) % size == front) {
                        System.out.println("Queue is full!");
                    } else {
                        System.out.println("Enter value: ");
                        int val = sc.nextInt();
                        if (front == -1){ 
                            front = 0;
                        }
                            rear = (rear + 1) % size;
                            queue[rear] = val;
                            System.out.println(val + " added to queue");
                        
                    }
                    break;
                    case 2:
                    if (front == -1) {
                        System.out.println("Queue is empty!");
                    } else {
                        System.out.println(queue[front] + "removed");
                        if (front == rear) {
                            front = rear = -1;
                        }
                        else {
                            front = (front + 1) % size;
                        }
                    }
                    break;
                    case 3:
                    if (front == -1) {
                        System.out.println("Queue is empty!");
                    } else {
                        System.out.println("Queue: ");
                        int i = front;
                        while (true) {
                            System.out.println(queue[i] + " ");
                            if (i == rear) 
                            break;
                            i = (i + 1) % size;
                        }
                        System.out.println();
                    }
                    break;
                    case 4:
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
