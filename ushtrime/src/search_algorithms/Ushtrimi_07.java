package search_algorithms;
/* Te krijohet nje array te tipit INT me elementet: 1, 4, 8, 10, 9, 3, 5, 2, 6, 7
 * Te percaktohet nje vlere x=2
 * Te gjendet lokacioni permes Binary Search - rekursive */

public class Ushtrimi_07 {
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

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Ushtrimi_07 ob = new Ushtrimi_07();
		int arr[] = { 1, 4, 8, 10, 9, 3, 5, 2, 6, 7 };
		int n = arr.length;
		int x = 2;
		int result = ob.binarySearch(arr, 0, n - 1, x);
		if (result == -1)
			System.out.println("Element not present");
		else
			System.out.println("Element found at index " + result);

	}

}
