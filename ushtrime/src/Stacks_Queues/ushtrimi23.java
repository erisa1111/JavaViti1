package Stacks_Queues;

import java.util.*;

public class ushtrimi23 {

	public static void main(String[] args) {
		// Creating object of Stack<Integer>
		Stack<Integer> stack = new Stack<Integer>();

		// adding element to stack
		stack.add(10);
		stack.add(20);
		stack.add(30);
		stack.add(40);

		// Print the Stack
		System.out.println("Stack: " + stack);

		// Print the current capacity of Stack
		System.out.println("Current capacity of Stack: " + stack.capacity());

		// Change the capacity to 20
		stack.ensureCapacity(30);

		// Print the current capacity of Stack
		System.out.println("New capacity of Stack: " + stack.capacity());

		// trims the capacity to the number of elements
		stack.trimToSize();

		// Print the current capacity of Stack
		System.out.println("Current capacity of Stack" + " after use of trimToSize() method: " + stack.capacity());

	}

}
