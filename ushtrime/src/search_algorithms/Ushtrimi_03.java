package search_algorithms;
/* Te krijohet nje array te tipit INT me elementet: 1, 2, 3, 4, 5, 6, 7, 8, 9, 10
 * Te percaktohet nje vlere x=2
 * Te gjendet lokacioni permes Binary Search - iterative.*/

public class Ushtrimi_03 {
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

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Ushtrimi_03 ob = new Ushtrimi_03();
		int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
		int x = 2;
		int result = ob.binarySearch(arr, x);
		if (result == -1)
			System.out.println("Element not present");
		else
			System.out.println("Element found at " + "index " + result);

	}

}
