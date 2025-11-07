package Stacks_Queues;

import java.util.*;

public class ushtrimi10 {
	/* Te krijohet nje stack i zbrazet i tipit string
	 * Te shtohen stringjet (push): A, B, C, D, C
	 * Te shfaqet Stack
	 * Te shfaqet cili eshte top elementi ne stack (peek)
	 * Te shfaqet Stack i perditesuar*/

	// Java code to illustrate peek() function 


	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Creating an empty Stack 
		Stack<String> STACK = new Stack<String>(); 

		// Use push() to add elements into the Stack 
		STACK.push("A"); 
		STACK.push("B"); 
		STACK.push("C"); 
		STACK.push("C"); 
		STACK.push("D"); 

		// Displaying the Stack 
		System.out.println("Initial Stack: " + STACK); 

		// Fetching the element at the head of the Stack 
		System.out.println("The element at the top of the"
						+ " stack is: " + STACK.peek()); 

		// Displaying the Stack after the Operation 
		System.out.println("Final Stack: " + STACK);

	}

}
