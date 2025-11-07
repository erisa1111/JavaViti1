package Stacks_Queues;

import java.util.*;

public class ushtrimi21 {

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

		// A collection is created
		Collection<String> c = new ArrayList<String>();
		c.add("C");
		c.add("D");
		c.add("E");
		c.add("B");
		c.add("A");

		// Displaying the Stack
		System.out.println("The Stack is: " + stack);

		// Appending the collection to the Stack
		stack.addAll(1, c);

		// Clearing the Stack using clear() and displaying
		System.out.println("The new Stack is: " + stack);
		Stack<Integer> stack1 = new Stack<Integer>();

		// Use add() method
		// to add elements in the Stack
		stack1.add(10);
		stack1.add(20);
		stack1.add(30);
		stack1.add(40);
		stack1.add(50);

		// A collection is created
		Collection<Integer> c1 = new ArrayList<Integer>();
		c1.add(1);
		c1.add(2);
		c1.add(3);

		// Displaying the Stack
		System.out.println("The Stack is: " + stack1);

		// Appending the collection to the Stack
		stack1.addAll(2, c1);

		// Clearing the Stack using clear() and displaying
		System.out.println("The new Stack is: " + stack1);

	}

}
