package Stacks_Queues;
import java.util.*;
public class ushtrimi07 {

	public static void main(String[] args) {
		// Creating an empty Stack
		Stack<Integer> STACK = new Stack<Integer>();

		// Use add() method to add elements
		STACK.push(10);
		STACK.push(15);
		STACK.push(30);
		STACK.push(20);
		STACK.push(5);

		// Displaying the Stack
		System.out.println("Initial Stack: " + STACK);

		// Removing elements using pop() method
		System.out.println("Popped element: " + STACK.pop());
		System.out.println("Popped element: " + STACK.pop());

		// Displaying the Stack after pop operation
		System.out.println("Stack after pop operation " + STACK);
	}

}
