package Sets_Maps;

//Liang - Faqe 843 - Listing 21.4 - TestTreeSet

/* Te krijohet nje bashkesi e tipit string.
* Te shtohen stringjet (add): London, Paris, New York, San Francisco, Beijing, New York
* Te krijohet nje TreeSet me elemente nga bashkesia e krijuar
* Te shfaqet TreeSet
* Te shfaqet elementi i pare nga TreeSet
* Te shfaqet elementi i fundit nga TreeSet
* Te shfaqen elementet qe jane para stringut "New York"
* Te shfaqen elementet duke filluar nga stringu "New York"
* Te shfaqet lower("P") nga TreeSet
* Te shfaqet higher("P") nga TreeSet
* Te shfaqet floor("P") nga TreeSet
* Te shfaqet ceiling("P") nga TreeSet
* Te shfaqet pollFirst() nga TreeSet
* Te shfaqet pollLast() nga TreeSet
* Te shfaqet TreeSet i mbetur */

import java.util.*;

public class ushtrimi_04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Create a hash set
		Set<String> set = new HashSet<>();

		// Add strings to the set
		set.add("London");
		set.add("Paris");
		set.add("New York");
		set.add("San Francisco");
		set.add("Beijing");
		set.add("New York");

		TreeSet<String> treeSet = new TreeSet<>(set);
		System.out.println("Sorted tree set: " + treeSet);

		// Use the methods in SortedSet interface
		System.out.println("first(): " + treeSet.first());
		System.out.println("last(): " + treeSet.last());
		System.out.println("headSet(\"New York\"): " + treeSet.headSet("New York"));
		System.out.println("tailSet(\"New York\"): " + treeSet.tailSet("New York"));

		// Use the methods in NavigableSet interface
		System.out.println("lower(\"P\"): " + treeSet.lower("Paris"));
		System.out.println("higher(\"P\"): " + treeSet.higher("Paris"));
		System.out.println("floor(\"P\"): " + treeSet.floor("Paris"));
		System.out.println("ceiling(\"P\"): " + treeSet.ceiling("Paris"));
		System.out.println("pollFirst(): " + treeSet.pollFirst());
		System.out.println("pollLast(): " + treeSet.pollLast());
		System.out.println("New tree set: " + treeSet);

	}

}
