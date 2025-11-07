package Stacks_Queues;

import java.util.*;

public class ushtrimi37 {

public static void main(String[] args) 
		// TODO Auto-generated method stub
		throws Exception 
		{ 

			try { 

				// Creating object of Stack<Integer> 
				Stack<String> 
					stack = new Stack<String>(); 

				// Populating stack1 
				stack.add("A"); 
				stack.add("B"); 
				stack.add("C"); 
				stack.add("D"); 
				stack.add("E"); //stack.subList(2, 4)

				// print stack 
				System.out.println("Original stack: "
								+ stack); 

				// getting the subList 
				// using subList() method 
				List<String> stack2 = stack.subList(2, 4); 

				// print the subList 
				System.out.println("SubStack of stack: "
								+ stack2); 
			} 

			catch (Exception e) { 
				System.out.println(e); 
			} 
		}
}


