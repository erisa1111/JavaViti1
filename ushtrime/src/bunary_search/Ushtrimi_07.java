package bunary_search;
/* Te krijohet nje array me elementet: 10,20,30,40,50
 * Te vendoset x=30.
 * Te gjendet ne cilin pozicion eshte ky element permes Arrays.binarySearch
 */
import java.util.Arrays; 
public class Ushtrimi_07 {
	public static void main(String args[]){  
        int arr[] = {10,20,30,40,50};  
        int x = 10;  
        int result = Arrays.binarySearch(arr,x);  
        if (result < 0)  
            System.out.println("Element is not found!");  
        else  
            System.out.println("Element is found at index: "+result);  
    }  

}
