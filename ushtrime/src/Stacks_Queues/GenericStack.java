package Stacks_Queues;
//fq 777,  19.1

public class GenericStack <E> {
	private java.util.ArrayList<E> list = new java.util.ArrayList<>();
	public int getsize() {
		return list.size();
	}	
	
	public E peek() {
		return list.get(getsize()-1);
	}
	
	public void push(E o) {
		list.add(o);
	}
	public E pop() {
		E o = list.get(getsize()-1);
		//list.remove(getSize() - 1);
		list.remove(o);
		return o;
	}
	public boolean isEmpty() {
		return list.isEmpty(); 
	}
	@Override
	public String toString() {
		return "stack: " + list.toString();
	}

	

}
