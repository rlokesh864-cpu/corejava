package Queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeExample {
    public static void main(String[] args) {
        Deque<String> deque = new ArrayDeque<>();

        deque.offerLast("A");
        deque.offerLast("B");
        deque.offerLast("C");
        System.out.println("Queue Mode: " + deque);
        System.out.println("Removed (FIFO): " + deque.pollFirst());

        deque.push("X");
        deque.push("Y");
        deque.push("Z");
        System.out.println("Stack Mode: " + deque);
        System.out.println("Popped (LIFO): " + deque.pop());
    }
}
