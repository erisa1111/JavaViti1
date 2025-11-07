package Stacks_Queues;
import java.util.*;

public class ushtrimi32 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Creating an empty Stack
		Stack<Integer> stack = new Stack<Integer>();

		// Use add() method to add elements into the Queue
		stack.add(10);
		stack.add(15);
		stack.add(30);
		stack.add(20);
		stack.add(5);

		// Displaying the Stack
		System.out.println("Stack: " + stack);

		// Creating another Stack to copy
		Object copy_Stack =(Stack) stack.clone();

		// Displaying the copy of Stack
		System.out.println("The cloned Stack is: " + copy_Stack);

	}

}
