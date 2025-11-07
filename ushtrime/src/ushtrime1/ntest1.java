package ushtrime1;
import java.util.*;

public class ntest1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char [] elem= {'A','b','b','c','D','e','f','a','a','g'};
		Map <Character, Integer> map1= new HashMap<Character, Integer>();
		Set<Character> set1=new HashSet<Character>();
		int count=0;
		for(int i=0; i<elem.length; i++) {
			if(!set1.contains(elem[i])) {
				set1.add(elem[i]);
				//count++;
			}
			else if(set1.contains(elem[i])) {
				count++;
				map1.put(elem[i], count);
			}
			
			
		}
		System.out.println(set1);
		System.out.println(map1);

	}

}
