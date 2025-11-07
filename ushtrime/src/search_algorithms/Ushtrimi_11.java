package search_algorithms;
/* Te krijohet nje array te tipit CHAR me elementet: 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j'
 * Te percaktohet nje vlere x='b'
 * Te gjendet lokacioni permes Linear Search */

public class Ushtrimi_11 {
	public static int search(char arr[], int x) {
		int n = arr.length;
		for (int i = 0; i < n; i++) {
			if (arr[i] == x)
				return i;
		}
		return -1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char arr[] = { 'a', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'b' };
		char x = 'b';

		int result = search(arr, x);
		if (result == -1)
			System.out.print("Element is not present in array");
		else
			System.out.print("Element is present at index " + result);

	}

}
