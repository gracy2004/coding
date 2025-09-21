import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();

        // Enqueue operation (Adding elements)
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println("Queue: " + queue); // Output: Queue: [10, 20, 30]

        // Peek operation (View front element)
        System.out.println("Front element: " + queue.peek()); // Output: 10

        // Dequeue operation (Removing element)
        System.out.println("Dequeued element: " + queue.poll()); // Output: 10
        System.out.println("Updated Queue: " + queue); // Output: [20, 30]

        // Checking if queue is empty
        System.out.println("Is queue empty? " + queue.isEmpty()); // Output: false

        // Size of queue
        System.out.println("Queue size: " + queue.size()); // Output: 2
    }
}
