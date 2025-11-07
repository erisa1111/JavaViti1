package Stacks_Queues;

import java.util.*;

public class ushtrimi13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Creating an empty Stack
		Stack<Integer> STACK = new Stack<Integer>();

		// Stacking int values
		STACK.push(8);
		STACK.push(5);
		STACK.push(9);
		STACK.push(7);
		STACK.push(4);
		STACK.push(9);
		STACK.push(2);
		STACK.push(1);
		STACK.push(4);
		// munesh me perdor edhe add
		STACK.add(4);

		// Displaying the Stack
		System.out.println("The stack is: " + STACK);

		// Checking for the element 9
		System.out.println("Does the stack contains '9'? " + STACK.search(7));
		// e kthen indeksin edhe -1 nese nuk ekziston

		// Checking for the element 10
		System.out.println("Does the stack contains '10'? " + STACK.search(10));

		// Checking for the element 11
		System.out.println("Does the stack contains '11'? " + STACK.search(11));

		// Use add() method to add elements in the Stack
		
		Stack<Integer> stack1 = new Stack<Integer>();
		stack1.add(10);
		stack1.add(20);
		stack1.add(30);
		stack1.add(40);
		stack1.add(50);

		// Output the Stack
		System.out.println("Stack: " + stack1);

		// Initial size
		System.out.println("The initial size is: " + stack1.size());

		// Remove the element at 1st position
		stack1.removeElementAt(3);
		stack1.clone();

		// Print the final Stack
		System.out.println("Final Stack: " + stack1);

		// Final size
		System.out.println("The final size is: " + stack1.size());
		
		Stack<String> stack = new Stack<String>(); 

		// Use add() method to add elements in the Stack 
		stack.add("A"); 
		stack.add("B"); 
		stack.add("A"); 
		stack.add("10"); 
		stack.add("20"); 

		// Output the Stack 
		System.out.println("Stack: " + stack); 

		// Initial size 
		System.out.println("The initial size is: "
						+ stack.size()); 

		// Remove the element at 3rd position 
		stack.removeElementAt(2); 

		// Print the final Stack 
		System.out.println("Final Stack: " + stack); 

		// Final size 
		System.out.println("The final size is: "
						+ stack.size());
		
		Stack<Integer> stack2 = new Stack<Integer>(); 

		// Use add() method to add elements into the Queue 
		stack2.add(10); 
		stack2.add(15); 
		stack2.add(30); 
		stack2.add(20); 
		stack2.add(5); 
		stack2.add(0, null);
		System.out.println(stack2.capacity());
		System.out.println(stack2.contains(10));

		// Displaying the Stack 
		System.out.println("Stack: " + stack2); 

		// removeAllElementsing the Stack 
		// using removeAllElements() method 
		stack2.removeAllElements(); 

		// Displaying the final Stack after removeAllElementsing 
		System.out.println("The final Stack: " + stack2); 
		
		Stack<String> stack3 = new Stack<>(); 

		// Use add() method to add elements in the Stack 
		stack3.add("A"); 
		stack3.add("B"); 
		stack3.add("A"); 
		stack3.add("10"); 
		stack3.add("20"); 
		System.out.println(stack3.elementAt(0));
		System.out.println(stack3.isEmpty());

		// Output the Stack 
		System.out.println("Stack: " + stack3); 

		// Remove the element using remove() 
		boolean res = stack3.remove("C"); 

		// Print the removed element 
		System.out.println("Was 20 removed: "
						+ res); 

		// Print the final Stack 
		System.out.println("Final Stack: "
						+ stack3); 
		
		
		// Creating an empty Stack 
				Stack<Integer> stack4 = new Stack<Integer>(); 

				// Use add() method to add elements in the Stack 
				stack4.add(10); 
				stack4.add(20); 
				stack4.add(30); 
				stack4.add(40); 
				stack4.add(50); 

				// Output the Stack 
				System.out.println("Stack: " + stack4); 

				// Remove the element using remove() 
				boolean res4 = stack4.remove(Integer.valueOf(10)); 

				// Print the removed element 
				System.out.println("Was 10 removed: "
								+ res4); 

				// Print the final Stack 
				System.out.println("Final Stack: "
								+ stack4); 
	} 

	}


