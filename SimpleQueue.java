import java.util.LinkedList;
import java.util.Queue;

public class SimpleQueue {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();

        // Enqueue operation
        queue.offer(100);
        queue.offer(90);
       

        System.out.println("Queue: " + queue); // Output: [10, 20, 30]

        // Dequeue operation
        System.out.println("Dequeued: " + queue.poll()); // Output: 10

        // Peek operation
        System.out.println("Front element: " + queue.peek()); // Output: 20

        // Checking if queue is empty
        System.out.println("Is queue empty? " + queue.isEmpty()); // Output: false

        // Size of queue
        System.out.println("Queue size: " + queue.size()); // Output: 2
    }
}
