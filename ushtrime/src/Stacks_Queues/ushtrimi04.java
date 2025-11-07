package Stacks_Queues;

public class ushtrimi04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Patient patient1 = new Patient("John", 2);
		Patient patient2 = new Patient("Jim", 1);
		Patient patient3 = new Patient("Tim", 5);
		Patient patient4 = new Patient("Cindy", 7);
		
		MyPriorityQueue<Patient> priorityQueue = new MyPriorityQueue<>();
		priorityQueue.enqueue(patient1);
		priorityQueue.enqueue(patient2);
		priorityQueue.enqueue(patient3);
		priorityQueue.enqueue(patient4);
		
		while (priorityQueue.getSize() > 0) {
			System.out.print(priorityQueue.dequeue() + " ");}
		
		//Patient.compareTo(patient1);
			
	}
	
	static class Patient implements Comparable<Patient> {
		private String name;
		private int priority;
		
		public Patient(String name, int priority) {
			this.name = name;
			this.priority = priority; }
		
		@Override
		public String toString() {
			return name + "(priority:" + priority + ")"; }
		
		
		public  int compareTo(Patient patient) {
			System.out.println(patient.priority);
			System.out.println(this.priority);
			return this.priority - patient.priority;
		}

	}
}


	
