package Sets_Maps;
/* 21.2.7
* Show the output of the following code:
* [ABC] */

import java.util.*;

public class ushtrimi_09 {
	public static void main(String[] args) {
		Set<String> set = new TreeSet<>(Comparator.comparing(String::length));
		set.add("ABC");
		//set.add("ACB");
		set.add("ABD");
		//set.add("ABBD");
		System.out.println(set);
	}

}
