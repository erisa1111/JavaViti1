package bunary_search;
/* Te krijohet nje array me elementet: 2, 3, 4, 10, 40
 * Te vendoset x=10.
 * Te gjendet ne cilin pozicion eshte ky element permes Arrays.binarySearch
 * Te shfaqet ne cilin pozicion eshte, ose te shfaqet qe nuk gjendet ne rast se mungon.
 */

import java.util.Arrays; 
public class Ushtrimi_04 {
    public static void main(String args[]){  
        int arr[] = {2, 3, 4, 40, 10};  
        int x = 10;  
        int result = Arrays.binarySearch(arr,x);  
        if (result < 0)  
            System.out.println("Element is not found!");  
        else  
            System.out.println("Element is found at index: "+result);  
    }  
	

}
