package Sets_Maps;
//Liang - Faqe 853 - Listing 21.8 - TestMap

/* Te krijohet nje map HashMap (String, Integer).
* Te vendosen ne map (Smith=30, Anderson=31, Lewis=29, Cook=29)
* Te shfaqen elementet e HashMap
* Te krijohet nje map TreeMap me elemente nga HashMap
* Te shfaqen elementet e TreeMap
* Te krijohet nje map LinkedHashMap
* Te vendosen ne LinkedHashMap (Smith=30, Anderson=31, Lewis=29, Cook=29)
* Te shfaqet mosha e Lewis
* te shfaqen elementet e LinkedHashMap
* Permes forEach te shfaqet emri dhe mosha e secilit nga LinkedHashMap  */

import java.util.*;

public class ushtrimi_10 {
	public static void main(String[] args) {
		// Create a HashMap
		Map<String, Integer> hashMap = new HashMap<>();
		hashMap.put("Smith", 30);
		hashMap.put("Anderson", 31);
		hashMap.put("Lewis", 29);
		hashMap.put("Cook", 29);

		System.out.println("Display entries in HashMap");
		System.out.println(hashMap + "\n");

		// Create a TreeMap from the preceding HashMap
		Map<String, Integer> treeMap = new TreeMap<>(hashMap);
		System.out.println("Display entries in ascending order of key");
		System.out.println(treeMap);

		// Create a LinkedHashMap
		Map<String, Integer> linkedHashMap = new LinkedHashMap<>(16, 0.75f, true);
		linkedHashMap.put("Smith", 30);
		linkedHashMap.put("Anderson", 31);
		linkedHashMap.put("Lewis", 29);
		linkedHashMap.put("Cook", 29);
		//linkedHashMap.put("ERISA", 33);
		//linkedHashMap.put("Cook11", 240);

		// Display the age for Lewis
		System.out.println("\nThe age for " + "Lewis is " + linkedHashMap.get("Lewis"));

		System.out.println("Display entries in LinkedHashMap");
		System.out.println(linkedHashMap);

		// Display each entry with name and age
		System.out.print("\nNames and ages are:  ");
		treeMap.forEach((name, age) -> System.out.print(name + ": " + age + "  "));
	}

}
