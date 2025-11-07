package Sets_Maps;
//Liang - Faqe 843 - Listing 21.4 - TestTreeSet

/* Te krijohet nje bashkesi e tipit string.
* Te shtohen stringjet (add): red, green, yellow
* Te krijohet nje bashkesi tjeter e tipit string.
* Te shtohen stringjet (add): red, blue, yellow
* Te shfaqet bashkesia 1 dhe bashkesia 2
* Te shtohen te gjitha elementet e bashkesise 2 ne bashkesine 1
* Te shfaqet bashkesia 1 dhe bashkesia 2
* Te largohen te gjitha elementet e bashkesise 2 ne bashkesine 1
* Te shfaqet bashkesia 1 dhe bashkesia 2
* Te nxjerren te gjitha elementet e bashkesise 2 qe jane ne bashkesine 1
* Te shfaqet bashkesia 1 dhe bashkesia 2
* Te fshihen te gjitha elementet e bashkesise 1
* Te shfaqet bashkesia 1 dhe bashkesia 2 */

import java.util.*;

public class Ushtrimi_06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Create a hash set
		Set<String> set1 = new HashSet<>();

		// Add strings to the set
		set1.add("red");
		set1.add("yellow");
		set1.add("green");

		// Create a hash set
		Set<String> set2 = new HashSet<>();

		// Add strings to the set
		set2.add("red");
		set2.add("yellow");
		set2.add("blue");

		System.out.println(set1);
		System.out.println(set2);

		set1.addAll(set2);
		System.out.println("\n" + set1);
		System.out.println(set2);

		set1.removeAll(set2);
		System.out.println("\n" + set1);
		System.out.println(set2);

		set1.retainAll(set2);
		System.out.println("\n" + set1);
		System.out.println(set2);

		set1.add("red");
		set1.add("yellow");
		set1.add("green");

		System.out.println("\n" + set1);

		set1.clear();
		System.out.println("\n" + set1);
		System.out.println(set2);

	}

}
