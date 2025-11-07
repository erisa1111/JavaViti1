package search_algorithms;
/* Te krijohet nje array te tipit CHAR me elementet: 'a', 'd', 'h', 'j', 'i', 'c', 'e', 'b', 'f', 'g'
 * Te percaktohet nje vlere x='b'
 * Te gjendet lokacioni permes Binary Search - rekursive */

public class Ushtrimi_17 {
	int binarySearch(char arr[], int l, int r, int x) {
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
		Ushtrimi_17 ob = new Ushtrimi_17();
		char arr[] = { 'a', 'd', 'h', 'j', 'i', 'c', 'e', 'b', 'f', 'g' };
		int n = arr.length;
		char x = 'g';
		int result = ob.binarySearch(arr, 0, n - 1, x);
		if (result == -1)
			System.out.println("Element not present");
		else
			System.out.println("Element found at index " + result);
	}

}
