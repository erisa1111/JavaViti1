package prove;

import java.util.*;

public class sets {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PriorityQueue<Integer> q = new PriorityQueue<>();
		q.add(4);
		q.add(3);
		q.add(1);
		q.add(5);
		System.out.println(q);
		q.remove();
		System.out.println(q);
		Set<String> a = new HashSet<String>();
		a.add("San Francisco");
		a.add("New York");
		a.add("London");
		a.add("Paris");
		a.add("London");
		System.out.println(a);
		TreeSet<String> treeset = new TreeSet<>(a);
		System.out.println(treeset);
		System.out.println(treeset.first());
		System.out.println(treeset.headSet("New York"));
		System.out.println(treeset.headSet("New York"));
		System.out.println("lower(\"P\"):" +treeset.lower("Paris"));
		System.out.println("higher(\"P\"):" +treeset.higher("Paris"));
		System.out.println("floor(\"P\"):" +treeset.floor("Paris"));
		System.out.println("ceiling(\"P\"):" +treeset.ceiling("Paris"));
		System.out.println("");
		System.out.println("lower(\"P\"):" +treeset.lower("P"));
		System.out.println("higher(\"P\"):" +treeset.higher("P"));
		System.out.println("floor(\"P\"):" +treeset.floor("P"));
		System.out.println("ceiling(\"P\"):" +treeset.ceiling("P"));
		Set<String> one = new TreeSet<>(Comparator.comparing(String ::length));
		one.add("abce");
		one.add("abcd");
		System.out.println(one);
		// elementet me gjateis te njejte nuk i shton
		Set<String> two = new HashSet<String>();
		
	    //nuk munesh me ju qase elementeve me indeks tek bashkeiste
		/*System.out.println(a.toString().toUpperCase());
		/*for(int i=0; i< a.size(); i++) {	
		}
		Set<String> b = new HashSet<String>();
		b.add("San Francisco");
		b.add("Beijing");
		b.add("New York");
		b.add("London");
		b.add("Paris");
		System.out.println(b.size());
		b.remove("London");
		Set<String> c = new HashSet<String>();
		c.add("shangai");
		c.add("London");
		c.add("Paris");
		System.out.println(c.size());
		System.out.println(c.contains("taipet"));
		b.addAll(c);
		b.removeAll(c);
		System.out.println(b);
		b.retainAll(c);
		System.out.println(b);*/
		
		
		
		
		
		
		

	}

}
