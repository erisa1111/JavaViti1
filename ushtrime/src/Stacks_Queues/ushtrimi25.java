package Stacks_Queues;

import java.util.*;

public class ushtrimi25 {

	public static void main(String[] args) {
		// Creating an empty Stack
		Stack<String> stack = new Stack<String>();

		// Use add() method to add elements in the Stack
		stack.add("A");
		stack.add("B");
		stack.add("C");
		stack.add("D");
		stack.add("C");
		stack.add("C");

		// Displaying the Stack
		System.out.println("Stack: " + stack);

		// The first position of an element
		// is returned
		System.out.println("The first occurrence" + " of C is at last index:" + stack.indexOf("C"));

		// Get the last occurrence of Geeks
		// using lastIndexOf() method
		System.out.println(
				"The last occurrence" + " of C is at last index: " + stack.lastIndexOf("C", stack.lastIndexOf("C")));

	}

}
