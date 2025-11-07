package ushtrime_test2;
import java.util.*;
public class shkronja_e_madhe {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Collection<String> emrat = new ArrayList<>();
		emrat.add("erisa");
		emrat.add("floriani");
		emrat.add("flamuri");
		/*String s ="shkolla";
		Object shkronja_pare = (Object)(s.charAt(0));
		String shkronja = (String)shkronja_pare;
		System.out.println(shkronja.toUpperCase() + "shkolla".substring(1));*/
		
		//System.out.println((Object)(s.charAt(0)));
		/*for(int i=0; i<emrat.size(); i++) {
			//System.out.println(emrat.remove(i));
			
		}*/
		/*for(int i=0; i<emrat.size(); i++) {
			
		     
		}*/
		LinkedList<String> lidhur =  new LinkedList<String>();
		lidhur.add("abc");
		lidhur.add("abv");
		lidhur.add("abb");
		lidhur.add("abn");
		
		ArrayList<String> mbiemrat = new ArrayList<String>();
		mbiemrat.add("Matoshi");
		mbiemrat.add("Matoshi");
		mbiemrat.add("Matoshi");
		emrat.addAll(mbiemrat);
		//kjo paraqet error
		//emrat.add(mbiemrat);
		//emrat.remove(mbiemrat);
		//emrat.removeAll(mbiemrat);
		//System.out.println(emrat);
		//emrat.retainAll(mbiemrat);
		//emrat.clear();
		//emrat.contains(mbiemrat);
		//emrat.contains("Matoshi");
		System.out.println(emrat);
		
		
		
				
					
				
				
			
		

	
	}
}
