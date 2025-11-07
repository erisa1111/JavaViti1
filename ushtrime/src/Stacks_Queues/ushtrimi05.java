package Stacks_Queues;

import java.util.*;

public class ushtrimi05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Creating an empty Stack
		Stack<String> STACK = new Stack<String>();

		// Use push() to add elements into the Stack
		STACK.push("A");
		STACK.push("B");
		STACK.push("C");
		STACK.push("D");
		STACK.push("C");

		// Displaying the Stack
		System.out.println("Initial Stack: " + STACK);

		// Pushing elements into the stack
		STACK.push("E");
		STACK.push("F");

		// Displaying the final Stack
		System.out.println("Final Stack: " + STACK);

	}

}
