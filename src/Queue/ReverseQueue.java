package Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class ReverseQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Integer> queue = new LinkedList<>();
        System.out.println("Enter number of elements: ");
        int n = sc.nextInt();
        for(int i = 0; i < n; i++) {
            queue.add(sc.nextInt());
        }
        System.out.println("Original Queue: " + queue);
        Stack<Integer> stack = new Stack<>();
        while (!queue.isEmpty()) {
            stack.push(queue.poll());
        }
        while (!stack.isEmpty()) {
            queue.add(stack.pop());
        }
        System.out.println("Reversed Queue: " + queue);
        sc.close();
    }
}
