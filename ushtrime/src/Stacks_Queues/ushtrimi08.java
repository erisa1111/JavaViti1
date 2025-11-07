package Stacks_Queues;

import java.util.*;

public class ushtrimi08 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Creating an empty Stack
		Stack<String> STACK = new Stack<String>();

		// Use add() method to add elements
		STACK.push("A");
		STACK.push("B");
		STACK.push("C");
		STACK.push("D");
		STACK.push("C");

		// Displaying the Stack
		System.out.println("Initial Stack: " + STACK);

		// Removing elements using pop() method
		System.out.println("Popped element: " + STACK.pop());
		System.out.println("Popped element: " + STACK.pop());

		// Displaying the Stack after pop operation
		System.out.println("Stack after pop peration " + STACK);

	}

}
