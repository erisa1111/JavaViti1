package Stacks_Queues;

public class ushrtrimi03 {

	public static void main(String[] args) {
		// Create a stack
		GenericStack<String> stack = new GenericStack<>();

		// Add elements to the stack
		stack.push("Tom"); // Push it to the stack
		System.out.println("(1) " + stack);

		stack.push("Susan"); // Push it to the the stack
		System.out.println("(2) " + stack);

		stack.push("Kim"); // Push it to the stack
		stack.push("Michael"); // Push it to the stack
		System.out.println("(3) " + stack);

		stack.pop();
		System.out.println(stack);

		// Remove elements from the stack
		System.out.println("(4) " + stack.pop());
		System.out.println("(5) " + stack.pop());
		System.out.println("(6) " + stack);

		// Create a queue
		test1<String> queue = new test1<>();

		// Add elements to the queue
		queue.enqueue("Tom"); // Add it to the queue
		System.out.println("(7) " + queue);

		queue.enqueue("Susan"); // Add it to the queue
		System.out.println("(8) " + queue);

		queue.enqueue("Kim"); // Add it to the queue
		queue.enqueue("Michael"); // Add it to the queue
		System.out.println("(9) " + queue);

		// Remove elements from the queue
		System.out.println("(10) " + queue.dequeue());
		System.out.println("(11) " + queue.dequeue());
		System.out.println("(12) " + queue);

	}

}
