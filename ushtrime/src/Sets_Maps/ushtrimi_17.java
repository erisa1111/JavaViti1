package Sets_Maps;
//Java program to demonstrate working of HashSet 

/* Te krijohet nje HashSet (String).
* Te vendosen ne HashSet (A, B, C)
* Te shfaqen elementet e HashSet
* Te vendosen ne HashSet (A, B)
* Te shfaqen elementet e HashSet te perditesuar
* Te vendosen ne HashSet 2 here null
* Te shfaqen elementet e HashSet  */

import java.util.HashSet;

public class ushtrimi_17 {
	public static void main(String[] args) {

		HashSet<String> hs = new HashSet<String>();
		// Adding elements to the HashSet
		hs.add("A");
		hs.add("B");
		hs.add("C");
		

		System.out.println("Before adding duplicate values \n\n" + hs);

		// Addition of duplicate elements
		hs.add("A");
		hs.add("B");

		System.out.println("\nAfter adding duplicate values \n\n" + hs);

		// Addition of null values
		hs.add(null);
		hs.add(null);

		// Displaying HashSet elements
		System.out.println("\nAfter adding null values \n\n" + hs);
	}

}
