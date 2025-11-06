package Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class QueueOfStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<String> queue = new LinkedList<>();
        System.out.println("Enter number of names: ");
        int n = sc.nextInt();
        sc.nextLine();
        for(int i = 0; i < n; i++) {
            System.out.println("Enter name: ");
            queue.add(sc.nextLine());
        }
        System.out.println("\nDequeuing all names in order: ");
        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
        sc.close();
    }
}
