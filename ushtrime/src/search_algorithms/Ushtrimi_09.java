package search_algorithms;
/* Te krijohet nje array te tipit INT me elementet: 1, 4, 8, 10, 9, 3, 5, 2, 6, 7
 * Te percaktohet nje vlere x=2
 * Te gjendet lokacioni permes Jump Search.*/

public class Ushtrimi_09 {
	public static int jumpSearch(int[] arr, int x) {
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
		// TODO Auto-generated method stub
		int arr[] = { 1, 4, 8, 10, 9, 3, 5, 2, 6, 7 };
		int x = 2;
		int index = jumpSearch(arr, x);
		if (index == -1)
			System.out.println("Element not present");
		else
			System.out.println("Element found at " + "index " + index);

	}

}
