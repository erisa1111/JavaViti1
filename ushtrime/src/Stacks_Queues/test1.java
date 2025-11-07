package Stacks_Queues;
//fq 967 listing 24.6

public class test1<E>{
	private java.util.LinkedList<E> list= new  java.util.LinkedList<>();
	
	public void enqueue(E e) {
		list.addLast(e);
	}
	
	public E dequeue() {
		return list.removeFirst();
	}
	
	public int getSize() {
		return list.size();
	}
	@Override
	public String toString() {
		return "Queue: "+ list.toString();
	}

		

}


