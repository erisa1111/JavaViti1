package search_algorithms;
/* Te krijohet nje array te tipit CHAR me elementet: 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j'
 * Te percaktohet nje vlere x='b'
 * Te gjendet lokacioni permes Binary Search - iterative.*/

public class Ushtrimi_13 {
	int binarySearch(char arr[], char x) {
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
		Ushtrimi_13 ob = new Ushtrimi_13();
		char arr[] = { 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j' };
		char x = 'j';
		int result = ob.binarySearch(arr, x);
		if (result == -1)
			System.out.println("Element not present");
		else
			System.out.println("Element found at " + "index " + result);

	}

}
