import java.util.PriorityQueue;

public class PriorityQueueExample {
    public static void main(String[] args) {
        PriorityQueue<Integer> queue = new PriorityQueue<>();

        // Enqueue operation
        queue.offer(30);
        queue.offer(10);
        queue.offer(20);

        System.out.println("Priority Queue: " + queue); // Output: Sorted order [10, 30, 20]

        // Dequeue operation (removes smallest element)
        System.out.println("Dequeued: " + queue.poll()); // Output: 10

        // Peek operation
        System.out.println("Front element: " + queue.peek()); // Output: 20
    }
}
