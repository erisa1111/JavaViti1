package bunary_search;
/* Te krijohet nje array me elementet: 10,20,30,40,50
 * Te vendoset x=30.
 * Te krahasohet x me elementin e mesem.
 * Nese x eshte i barabart me elementin e mesem, atehere e kthejme indeksin e atij elementi.
 * Nese x eshte me i madhe se elementi i mesem, atehere x eshte i vendosur ne gjysmen e dyte pas elementit te mesem, 
 * atehere e perserisim per pjesen e dyte.
 * Nese x eshte me i vogel se elementi i mesem, atehere x eshte i vendosur ne gjysmen e pare para elementit te mesem, 
 * atehere e perserisim per pjesen e pare. 
 * Te implementohet ne menyre rekursive.
 */

public class Ushtrimi_06 {
	public static int binarySearch(int arr[], int first, int last, int key) {
		if (last >= first) {
			int mid = first + (last - first) / 2;
			if (arr[mid] == key) {
				return mid;
			}
			if (arr[mid] > key) {
				return binarySearch(arr, first, mid - 1, key);
			} else {
				return binarySearch(arr, mid + 1, last, key);
			}
		}
		return -1;
	}

	public static void main(String args[]) {
		int arr[] = { 10, 20, 30, 40, 50 };
		int key = 30;
		int last = arr.length - 1;
		int result = binarySearch(arr, 0, last, key);
		if (result == -1)
			System.out.println("Element is not found!");
		else
			System.out.println("Element is found at index: " + result);
	}

}
