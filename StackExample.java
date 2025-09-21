import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        // Push operation (Adding elements)
        stack.push(10);
        stack.push(20);
        stack.push(30);

        // Peek operation (Viewing top element)
        System.out.println("Top element: " + stack.peek()); // Output: 30

        // Pop operation (Removing element)
        System.out.println("Popped element: " + stack.pop()); // Output: 30

        // Checking if stack is empty
        System.out.println("Is stack empty? " + stack.isEmpty()); // Output: false

        // Size of the stack
        System.out.println("Stack size: " + stack.size()); // Output: 2
    }
}
