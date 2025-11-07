package Sets_Maps;
/* 21.2.7
 * Show the output of the following code:
 * [ABC, ABD] */

import java.util.*;

public class ushtrimi_08 {
	public static void main(String[] args) {
		Set<String> set = new LinkedHashSet<>();
		Set<String> set1 = new HashSet<>();
		set.add("ABC");
		set.add("ABD");
		set.add("ACB");
		set1.add("ABC");
		set1.add("ABD");
		set1.add("ACB");
		set1.add("ADB");
		System.out.println(set);
		System.out.println(set1);
	}

}
