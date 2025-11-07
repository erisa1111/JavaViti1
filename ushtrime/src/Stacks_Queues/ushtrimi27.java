package Stacks_Queues;

import java.util.*;

public class ushtrimi27 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Creating an empty Stack
		Stack<String> stack = new Stack<String>();

		// Use add() method to add elements in the Stack
		stack.add("A");
		stack.add("B");
		stack.add("A");
		stack.add("10");
		stack.add("20");
		stack.add("A");
		System.out.println(stack.lastIndexOf("A"));

		// Output the Stack
		System.out.println("Stack: " + stack);

		// Creating an empty Stack
		Stack<String> colstack = new Stack<String>();

		// Use add() method to add elements in the Stack
		colstack.add("A");
		colstack.add("B");
		colstack.add("B");

		// Remove the head using remove()
		boolean changed = stack.removeAll(colstack);

		// Print the result
		if (changed)
			System.out.println("Collection removed");
		else
			System.out.println("Collection not removed");

		// Print the final Stack
		System.out.println("Final Stack: " + stack);

		// Creating an empty Stack
		Stack<String> stack2 = new Stack<String>();

		// Use add() method to add elements into the Stack
		stack2.add("A");
		stack2.add("B");
		stack2.add("C");
		stack2.add("4");
		stack2.add("C");

		// Displaying the Stack
		System.out.println("Stack: " + stack2);

		// Displaying the last element
		System.out.println("The last element is: " + stack2.lastElement());

	}

}
