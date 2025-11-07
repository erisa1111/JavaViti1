package Sets_Maps;

import java.util.*;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<String> set = new TreeSet<>(Comparator.comparing(String::length));
		Set<Integer> set1 = new TreeSet<Integer>();
		set.add("ABD");
		set.add("ABCD");
		set.add("ACDB");
		set.add("ADB");
		set.add("PT");
		set.add("TPCA");
		
		//System.out.println("");
		set1.add(60);
		set1.add(45);
		set1.add(57);
		set1.add(100);
		set1.add(55);
		set1.add(101);
		set1.add(107);
		// set1.inorder();
		// set.add("erisa");
		// set.add("eeee");
		// set.add("aaa");
		// set.add("AAA");
		System.out.println(set);
		System.out.println("");
		HashMap<String, Integer> map1 = new HashMap<String, Integer>();
		map1.put("erisa", 4);
		map1.put("flori", 5);
		map1.put("muli", 3);
		map1.put("mami", 1);
		map1.put("babi", 2);
		map1.put("era", 2);
		System.out.println(map1);
		System.out.println(map1.containsKey("flori"));
		System.out.println("jepe madhesine: " + map1.size());
		System.out.println("bone ni set me keys: " + map1.keySet());
		System.out.println("merri vlerat edhe i kthen si set: " + map1.values());
		System.out.println("merre erisen: " + map1.get("erisa"));
		System.out.println("largoje erisen: " + map1.remove("erisa"));
		System.out.println("jepe madhesine: " + map1.size());
		System.out.println(map1.containsKey("erisa"));
		TreeMap<Integer, String> map2 = new TreeMap<Integer, String>();
		map2.put(2, "errrr");
		map2.put(4, "eriii");
		map2.put(8, "ereeerrrr");
		map2.put(1, "lopa");
		System.out.println(map2);
		map2.remove(2);
		System.out.println(map2);
		System.out.println("2. " + new TreeMap<String, String>());

		TreeMap<String, Integer> map3 = new TreeMap<String, Integer>();
		String fjalia = "erisa mson shum po osht budallic dhe keshtu deshton shpesh here ne provime , budallic  erisa";
		String[] words = fjalia.split(" ");
		System.out.println(words);
		for (int i = 0; i < words.length; i++) {
			// System.out.println(words[i]);
			String key = words[i].toLowerCase();
			System.out.println(key);
			// System.out.println(words[i]);
			if (key.length() > 0) {
				// System.out.println(key);
				if (!map3.containsKey(key)) {
					map3.put(key, 1);
				} else {
					int value = map3.get(key);
					value++;
					map3.put(key, value);
				}
			}

		}
		System.out.println(map3);
		LinkedHashMap<Integer, String> map4= new LinkedHashMap<Integer, String>();
		HashMap<Integer, String> map5= new HashMap<Integer, String>();
		map4.put(1 ,"erisa");
		map4.put(null, "heehee");
		map4.put(2,null);
		map4.put(3,"maca");
		map4.put(null,"luani");
		map4.put(4,"qeni");
		map4.put(2,"cancer");
		map4.put(6,"peshku");
		map4.put(7,"aries");
		map4.get(1);
		
		map5.put(1 ,"erisa");
		map5.put(null, "heehee");
		map5.put(2,null);
		map5.put(3,"maca");
		map5.put(null,"luani");
		map5.put(4,"qeni");
		//map5.put(2,"cancer");
		map5.put(6,"peshku");
		map5.put(7,"aries");
		map5.get(1);
		
		System.out.println("this is the map4: ");
		System.out.println(map4);
		System.out.println("this is map5: ");
		System.out.println(map5);
	}
}
