package Stacks_Queues;
import java.util.*;

public class ushtrimi11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Creating an empty Stack 
		Stack<Integer> STACK = new Stack<Integer>(); 

		// Stacking int values 
		STACK.push(8); 
		STACK.push(5); 
		STACK.push(9); 
		STACK.push(2); 
		STACK.push(4); 
		//Stack<Integer> STACK1 = new Stack<Integer>(); 
		

		// Displaying the Stack 
		System.out.println("The stack is: " + STACK); 

		// Checking for the emptiness of stack 
		System.out.println("Is the stack empty? " + 
									STACK.empty()); 
		//System.out.println(STACK1.isEmpty());
		System.out.println("Is the stack empty? " + 
				STACK.isEmpty());

	}

}
