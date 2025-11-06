package Queue;

import java.util.PriorityQueue;
import java.util.Scanner;

public class Priorityqueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        System.out.println("Enter number of elements: ");
        int n = sc.nextInt();
        for(int i =0; i < n; i++) {
            pq.add(sc.nextInt());
        }
        System.out.println("\nRemoving elements in sorted order:");
        while (!pq.isEmpty()) {
            System.out.print(pq.poll() + " ");
        }
        sc.close();
    }
}
