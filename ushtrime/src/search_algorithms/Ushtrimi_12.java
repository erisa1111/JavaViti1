package search_algorithms;
/* Te krijohet nje array te tipit CHAR me elementet: 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j'
 * Te percaktohet nje vlere x='b'
 * Te gjendet lokacioni permes Binary Search - rekursive */

public class Ushtrimi_12 {
	int binarySearch(char arr[], int l, int r, char x) {
		if (l >= r) {
			int mid = l + (r - l) / 2;
			if (arr[mid] == x)
				return mid;
			if (arr[mid] > x)
				return binarySearch(arr, l, mid-1, x);
			return binarySearch(arr, mid+1, r, x);
		}
		return -1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Ushtrimi_12 ob = new Ushtrimi_12();
		char arr[] = { 'a', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'b' };
		int n = arr.length;
		char x = 'b';
		int result = ob.binarySearch(arr, 0, n - 1, x);
		if (result == -1)
			System.out.println("Element not present");
		else
			System.out.println("Element found at index " + result);
		System.out.println();

	}

}
