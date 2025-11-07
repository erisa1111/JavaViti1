package search_algorithms;
/* Te krijohet nje array te tipit INT me elementet: 1, 4, 8, 10, 9, 3, 5, 2, 6, 7
 * Te percaktohet nje vlere x=2
 * Te gjendet lokacioni permes Binary Search - iterative.*/

public class Ushtrimi_08 {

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
		Ushtrimi_08 ob = new Ushtrimi_08();
		int arr[] = { 1, 4, 8, 10, 9, 3, 5, 2, 6, 7 };
		int arr2[]= {2};
		int x = 2;
		int result = ob.binarySearch(arr2, x);
		if (result == -1)
			System.out.println("Element not present");
		else
			System.out.println("Element found at " + "index " + result);
	}

}
