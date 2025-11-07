package bunary_search;

//Java implementation of iterative Binary Search 

/* Te krijohet nje array me elementet: 2, 3, 4, 10, 40
* Te vendoset x=10.
* Te krahasohet x me elementin e mesem.
* Nese x eshte i barabart me elementin e mesem, atehere e kthejme indeksin e atij elementi.
* Nese x eshte me i madhe se elementi i mesem, atehere x eshte i vendosur ne gjysmen e dyte pas elementit te mesem, 
* atehere e perserisim per pjesen e dyte.
* Nese x eshte me i vogel se elementi i mesem, atehere x eshte i vendosur ne gjysmen e pare para elementit te mesem, 
* atehere e perserisim per pjesen e pare. 
* Te implementohet ne menyre iterative.
*/

public class Ushtrimi_03 {
	int binarySearch(int arr[], int x) 
	{ 
		int l = 0, r = arr.length - 1; 
		while (l <= r) { 
			int m = l + (r - l) / 2; 
			if (arr[m] == x) 
				return m; 
			if (arr[m] < x) 
				l = m + 1; 
			else
				r = m - 1; 
		} 
		return -1; 
	} 
	public static void main(String args[]) 
	{ 
		Ushtrimi_03 ob = new Ushtrimi_03(); 
		int arr[] = { 2, 3, 4, 10, 40 }; 
		int n = arr.length; 
		int x = 4; 
		int result = ob.binarySearch(arr, x); 
		if (result == -1) 
			System.out.println("Element not present"); 
		else
			System.out.println("Element found at " + "index " + result); 
	} 

}
