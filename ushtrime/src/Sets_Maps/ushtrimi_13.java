package Sets_Maps;
//Java program to demonstrate working of HashSet

/* Te krijohet nje HashSet me elementet: South Africa, Australia, India
* Te shfaqet HashSet i krijuar
* Te shfaqet nese India eshte ne HashSet
* Te shfaqet HashSet pasi qe te largohet Australia */

import java.util.*;

public class ushtrimi_13 {
	public static void main(String[] args) {
		HashSet<String> h = new HashSet<String>();

		// Adding elements into HashSet using add()
		h.add("India");
		h.add("Australia");
		h.add("South Africa");
		h.add("India");// adding duplicate elements

		// Displaying the HashSet
		System.out.println(h);
		System.out.println("List contains India or not:" + h.contains("India"));

		// Removing items from HashSet using remove()
		h.remove("Australia");
		System.out.println("List after removing Australia:" + h);
	}

}
