package Sets_Maps;
//Java program to demonstrate working of HashMap 

/* Te krijohet nje HashMap (Integer, String).
* Te vendosen ne HashMap (12 = A, 2 = B, 7 = C)
* Te shfaqen elementet e HashMap
* Te vendosen ne HashMap (12 = A)
* Te shfaqen elementet e HashMap te perditesuar */

import java.util.HashMap;

public class ushtrimi_18 {
	public static void main(String[] args) {

		/* This is how to declare HashMap */
		HashMap<Integer, String> hm = new HashMap<Integer, String>();

		/* Adding elements to HashMap */
		hm.put(12, "A");
		hm.put(2, "B");
		hm.put(7, "C");

		System.out.println("\nHashMap object output :\n\n" + hm);

		// store data with duplicate key
		hm.put(12, "A");

		System.out.println("\nAfter inserting duplicate key :\n\n" + hm);
	}

}
