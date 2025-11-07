package Sets_Maps;
//Liang - Faqe 857 - Listing 21.9 - CountOccurrenceOfWords

/* Te krijohet nje map TreeMap (String, Integer).
* Te shtohet nje tekst string: "Good morning. Have a good class. Have a good visit. Have fun!"
* Te krijohet nje array string me elemente nga fjalet ne fjaline e mesimperme
* Te numerohet sa here perseritet e njejta fjale dhe te vendoset ne treeMap
* Me forEach te shfaqen fjalet nga fjalia e mesiperme dhe sa here eshte perdorur e njejta fjale, te ruajtura ne TreeMap  */

import java.util.*;

public class ushtrimi_12 {
	public static void main(String[] args) {
		String text = "Good morning. Have a good class. Have a good visit. Have fun!";
		Map<String, Integer> map = new TreeMap<>();
		String[] words = text.split("[\\s+\\p{P}]");
		for (int i = 0; i < words.length; i++) {
			String key = words[i].toLowerCase();
			if (key.length() > 0) {
				if (!map.containsKey(key)) {
					map.put(key, 1);
				} else {
					int value = map.get(key);
					value++;
					map.put(key, value);
				}
			}
		}
		map.forEach((k, v) -> System.out.println(k + "\t" + v));
	}

}
