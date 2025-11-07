package Sets_Maps;
/* 21.2.7
 * Show the output of the following code:
 * set1 is [New York, Atlanta]
 * set2 is [New York, Atlanta]
 * set3 is [New York]
 * New York Atlanta */

import java.util.*;

public class ushtrimi_07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedHashSet<String> set1 = new LinkedHashSet<>();
		set1.add("New York");
		LinkedHashSet<String> set2 = set1;
		LinkedHashSet<String> set3 = (LinkedHashSet<String>) (set1.clone());
		set1.add("Atlanta");
		set1.add("flamuri");
		set2.add("erisa");
		set1.add("floru");
		System.out.println("set1 is " + set1);
		System.out.println("set2 is " + set2);
		System.out.println("set3 is " + set3);
		//set1.add("flamuri");
		set1.forEach(e -> System.out.print(e + " "));
		//dmth kur e ki clone e mer veq qat element te caktum per momentin qe e ka
		// a nese ja bon = me adresa ather edhe mesanej nese shton elemente te njana 
		// kan me dal te te dyjat.

	}

}
