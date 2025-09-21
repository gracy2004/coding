import java.util.Deque;
import java.util.LinkedList;

public class DequeExample {
    public static void main(String[] args) {
        Deque<Integer> deque = new LinkedList<>();

        // Insert at both ends
        deque.offerFirst(10);
        deque.offerLast(20);
        deque.offerFirst(5);

        System.out.println("Deque: " + deque); // Output: [5, 10, 20]

        // Remove from both ends
        System.out.println("Removed first: " + deque.pollFirst()); // Output: 5
        System.out.println("Removed last: " + deque.pollLast()); // Output: 20
        System.out.println("Dequeued: " + deque.poll()); // Output: 10

    }
}
