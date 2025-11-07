package Stacks_Queues;

public class Ushtrimi01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		java.util.Queue<String> queue = new java.util.LinkedList<>();
		java.util.Queue<Integer> queue1 = new java.util.LinkedList<>();
		queue.offer("Oklahoma");
		queue.offer("Indiana");
		queue.offer("Georgia");
		queue.offer("Texas");
		//System.out.println(queue1.remove());
		//queue1.remove();
		/*queue1.add(1);
		queue1.add(2);
		queue1.add(2);
		queue1.add(2);*/
		//queue.offer(1);
		System.out.println(queue1.poll());
		System.out.println(queue.offer("1"));
		queue.contains("Indiana");
		System.out.println(queue1);
		//System.out.println();
		System.out.println(queue1.peek());
		
		while (queue.size() > 0)
			System.out.print(queue.remove() + " ");

	}

}
