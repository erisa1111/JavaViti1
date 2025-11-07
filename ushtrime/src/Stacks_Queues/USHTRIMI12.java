package Stacks_Queues;
import java.util.*;
public class USHTRIMI12 {

	public static void main(String[] args) {
		Stack<String> STACK = new Stack<String>(); 

		// Stacking strings 
		STACK.push("A"); 
		STACK.push("B"); 
		STACK.push("C"); 
		STACK.push("D"); 
		STACK.push("E"); 

		// Displaying the Stack 
		System.out.println("The stack is: " + STACK); 

		// Checking for the emptiness of stack 
		System.out.println("Is the stack empty? " + 
									STACK.empty()); 

		// Popping out all the elements 
		 int size = STACK.size();
	     for(int i=0; i<size; i++)
	     System.out.println(STACK.pop()); 

		// Checking for the emptiness of stack 
		System.out.println("Is the stack empty? " +STACK.empty()); 

	
  }
}

