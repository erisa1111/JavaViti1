package Sets_Maps;
/* Te krijohet nje LinkedHashSet
 * Te shtohen elementet: A, B, C, D, A, E
 * Te shfaqet madhesia e LinkedHashSet
 * Te shfaqet LinkedHashSet
 * Te largohet elementi d nga LinkedHashSet
 * Te shfaqet duke tentuar qe te largohet elementi Z nga LinkedHashSet
 * Te kontrollohet nese A eshte ne LinkedHashSet
 * Te shfaqet LinkedHashSet e perditesuar */

import java.util.*;

public class ushtrimi_14 {
	public static void main(String[] args) {
		LinkedHashSet<String> linkedset = new LinkedHashSet<String>();

		// Adding element to LinkedHashSet
		linkedset.add("A");
		linkedset.add("B");
		linkedset.add("C");
		linkedset.add("D");

		// This will not add new element as A already exists
		linkedset.add("A");
		linkedset.add("E");

		System.out.println("Size of LinkedHashSet = " + linkedset.size());
		System.out.println("Original LinkedHashSet:" + linkedset);
		System.out.println("Removing D from LinkedHashSet: " + linkedset.remove("D"));
		System.out.println("Trying to Remove Z which is not " + "present: " + linkedset.remove("Z"));
		System.out.println("Checking if A is present=" + linkedset.contains("A"));
		System.out.println("Updated LinkedHashSet: " + linkedset);
	}

}
