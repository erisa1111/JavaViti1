package search_algorithms;
/* Te krijohet nje array te tipit CHAR me elementet: 'a', 'd', 'h', 'j', 'i', 'c', 'e', 'b', 'f', 'g'
 * Te percaktohet nje vlere x='b'
 * Te gjendet lokacioni permes Binary Search - iterative.*/

public class Ushtrimi_18 {
	int binarySearch(char arr[], int x) {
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
		Ushtrimi_18 ob = new Ushtrimi_18();
		char arr[] = { 'a', 'd', 'h', 'j', 'i', 'c', 'e', 'b', 'f', 'g' };
		char x = 'c';
		int result = ob.binarySearch(arr, x);
		if (result == -1)
			System.out.println("Element not present");
		else
			System.out.println("Element found at " + "index " + result);
	}

}
