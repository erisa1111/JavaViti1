package bunary_search;
/* Te krijohet nje array me elementet: 20, 30, 40, 10, 50
 * Te vendoset x=10.
 * Te krahasohet x me elementin e mesem.
 * Nese x eshte i barabart me elementin e mesem, atehere e kthejme indeksin e atij elementi.
 * Nese x eshte me i madhe se elementi i mesem, atehere x eshte i vendosur ne gjysmen e dyte pas elementit te mesem, 
 * atehere e perserisim per pjesen e dyte.
 * Nese x eshte me i vogel se elementi i mesem, atehere x eshte i vendosur ne gjysmen e pare para elementit te mesem, 
 * atehere e perserisim per pjesen e pare. 
 * Te implementohet ne menyre rekurzive.
 * Cka ndodhe nese x e vendosim ne 10. Pse?
 */

public class Ushtrimi_08 {
	int binarySearch(int arr[], int l, int r, int x) {
		if (r >= l) {
			int mid = l + (r - l) / 2;
			if (arr[mid] == x)
				return mid;
			if (arr[mid] > x)
				return binarySearch(arr, l, mid - 1, x);
			return binarySearch(arr, mid + 1, r, x);
		}
		return -1;
	}

	public static void main(String args[]) {
		Ushtrimi_08 ob = new Ushtrimi_08();
		int arr[] = { 20, 30, 40, 10, 50 };
		int n = arr.length;
		int x = 50;
		int result = ob.binarySearch(arr, 0, n - 1, x);
		if (result == -1)
			System.out.println("Element not present");
		else
			System.out.println("Element found at index " + result);
	}

}
