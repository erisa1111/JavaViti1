package search_algorithms;
/* Te krijohet nje array te tipit CHAR me elementet: 'a', 'd', 'h', 'j', 'i', 'c', 'e', 'b', 'f', 'g'
 * Te percaktohet nje vlere x='b'
 * Te gjendet lokacioni permes Binary Search - Jump Search.*/

public class Ushtrimi_19 {
	public static int jumpSearch(char[] arr, int x) {
		int n = arr.length;
		int step = (int) Math.floor(Math.sqrt(n));
		int prev = 0;
		while (arr[Math.min(step, n) - 1] < x) {
			prev = step;
			step += (int) Math.floor(Math.sqrt(n));
			if (prev >= n)
				return -1;
		}
		while (arr[prev] < x) {
			prev++;
			if (prev == Math.min(step, n))
				return -1;
		}
		if (arr[prev] == x)
			return prev;

		return -1;
	}

	public static void main(String[] args) {
		char arr[] = { 'a', 'd', 'h', 'j', 'i', 'c', 'e', 'b', 'f', 'g' };
		char x = 'b';
		int index = jumpSearch(arr, x);
		if (index == -1)
			System.out.println("Element not present");
		else
			System.out.println("Element found at " + "index " + index);
	}

}
