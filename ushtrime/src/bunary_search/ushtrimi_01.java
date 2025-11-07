package bunary_search;
/* Te krijohet nje array e tipit char me elementet: 'a', 'b', 'c', 'd', 'e'
 * Te gjendet ne cilin pozicion jane elementet a dhe p permes Arrays.binarySearch
 */
import java.util.Arrays;
public class ushtrimi_01 {
	   public static void main(String args[])
	    {
	      char characters[] = { 'a', 'b', 'c', 'd', 'e' };
	  
	      System.out.println(Arrays.binarySearch(characters, 'a'));
	      System.out.println(Arrays.binarySearch(characters, 'z'));
	    }

}
