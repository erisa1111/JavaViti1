package bunary_search;
/* Te krijohet nje array me elementet: 10,20,30,40,50
 * Te vendoset x=30.
 * Te krahasohet x me elementin e mesem.
 * Nese x eshte i barabart me elementin e mesem, atehere e kthejme indeksin e atij elementi.
 * Nese x eshte me i madhe se elementi i mesem, atehere x eshte i vendosur ne gjysmen e dyte pas elementit te mesem, 
 * atehere e perserisim per pjesen e dyte.
 * Nese x eshte me i vogel se elementi i mesem, atehere x eshte i vendosur ne gjysmen e pare para elementit te mesem, 
 * atehere e perserisim per pjesen e pare. 
 * Te implementohet ne menyre iterative.
 */

public class Ushtrimi_05 {
	public static void binarySearch(int arr[], int first, int last, int key) {
		int mid = (first + last) / 2;
		while (first <= last) {
			if (arr[mid] < key) {
				first = mid + 1;
			} else if (arr[mid] == key) {
				System.out.println("Element is found at index: " + mid);
				break;
			} else {
				last = mid - 1;
			}
			mid = (first + last) / 2;
		}
		if (first > last) {
			System.out.println("Element is not found!");
		}
	}

	public static void main(String args[]) {
		int arr[] = { 10, 20, 30, 40, 50 };
		int key = 50;
		int last = arr.length - 1;
		binarySearch(arr, 0, last, key);
	}

}
