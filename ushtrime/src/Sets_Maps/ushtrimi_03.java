package Sets_Maps;
//Liang - Faqe 842 - Listing 21.3 - TestLinkedHashSet

/* Te krijohet nje LinkedHashSet e tipit string.
* Te shthen stringjet (add): London, Paris, New York, San Francisco, Beijing
* Te shfaqet bashkesia
* Te shfaqen elementet e bashkesise me shkronja te vogla
* Te shfaqen elementet permes metodes forEach me shkronja te medha */

import java.util.*;

public class ushtrimi_03 {

	public static void main(String[] args) {
		// Create a hash set
		Set<String> set = new LinkedHashSet<>();
		set.add("London");
		set.add("Paris");
		set.add("New York");
		set.add("San Francisco");
		set.add("Beijing");
		set.add("New York");
		//Set<String> set1 = set;
		Set<String> set1 = new LinkedHashSet<>(set);
		System.out.println(set1==set);
		System.out.println(set1);
		System.out.println(set.equals(set1));
		int a=10;
		int b=a;
		//b=3;
		int c=10;
		//System.out.println(b==a);
		//System.out.println(c=a);

		// Add strings to the set
		
		/*System.out.println(set);

		// Display the elements in the hash set

		for (String element : set)
			System.out.print(element.toLowerCase() + " ");

		// Process the elements using a forEach method
		System.out.println();
		set.forEach(e -> System.out.print(e.toUpperCase() + " "));*/

	}

}
