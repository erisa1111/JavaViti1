package Sets_Maps;
/* 21.5.3
 * Show the output of the following code:
 * (1) {123=Steve Yao, 111=George Smith, 222=Steve Yao}
 * (2) {111=George Smith, 123=Steve Yao, 222=Steve Yao} */

import java.util.*;

public class ushtrimi_11 {
	public static void main(String[] args) {
		Map<Integer, String> map = new LinkedHashMap<>();
		map.put(123, "John Smith");
		map.put(111, "George Smith");
		map.put(123, "Steve Yao11");
		map.put(222, "Steve Yao");
		System.out.println("(1) " + map);
		System.out.println("(2) " + new TreeMap<Integer, String>(map));

		map.forEach((k, v) -> {
			if (k.equals(123))
				System.out.println(v);
		});
	}

}
