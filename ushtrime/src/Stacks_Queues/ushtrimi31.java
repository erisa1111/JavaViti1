package Stacks_Queues;

import java.util.*;

public class ushtrimi31 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Creating an empty Stack
		Stack<String> stack = new Stack<String>();

		// Use add() method to add elements into the Stack
		stack.add("A");
		stack.add("B");
		stack.add("C");
		stack.add("D");
		stack.add("C");

		// Displaying the Stack
		System.out.println("Stack: " + stack);

		// Creating another Stack to copy
		Object copy_Stack = stack.clone();
	    System.out.println(copy_Stack == stack);
	    System.out.println(copy_Stack.equals(stack));

		// Displaying the copy of Stack
		System.out.println("The cloned Stack is: " + copy_Stack);

	}

}
