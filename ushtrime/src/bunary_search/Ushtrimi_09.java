package bunary_search;

/* Te krijohet nje array me elementet: 20, 30, 40, 10, 50
 * Te vendoset x=10.
 * Te krahasohet x me elementin e mesem.
 * Nese x eshte i barabart me elementin e mesem, atehere e kthejme indeksin e atij elementi.
 * Nese x eshte me i madhe se elementi i mesem, atehere x eshte i vendosur ne gjysmen e dyte pas elementit te mesem, 
 * atehere e perserisim per pjesen e dyte.
 * Nese x eshte me i vogel se elementi i mesem, atehere x eshte i vendosur ne gjysmen e pare para elementit te mesem, 
 * atehere e perserisim per pjesen e pare. 
 * Te implementohet ne menyre Iterative.
 * Cka ndodhe nese x e vendosim ne 10. Pse?
 */
public class Ushtrimi_09 {
	int binarySearch(int arr[], int x) {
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

	public static void main(String args[]) {
		Ushtrimi_09 ob = new Ushtrimi_09();
		//int arr[] = {10, 20, 30, 40, 45, 50 };
		int arr[] = { 20, 30, 40, 10, 50 };
		int n = arr.length;
		int x = 10;
		int result = ob.binarySearch(arr, x);
		if (result == -1)
			System.out.println("Element not present");
		else
			System.out.println("Element found at " + "index " + result);
	}

}
