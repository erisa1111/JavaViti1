package search_algorithms;
/* Te krijohet nje array te tipit INT me elementet: 1, 2, 3, 4, 5, 6, 7, 8, 9, 10
 * Te percaktohet nje vlere x=2
 * Te gjendet lokacioni permes interpolation search.*/

public class Ushtrimi_05 {
	static int arr[] = new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };

	static int interpolationSearch(int x) {
		int lo = 0, hi = (arr.length - 1);
		while (lo <= hi && x >= arr[lo] && x <= arr[hi]) {

			if (lo == hi) {
				if (arr[lo] == x)
					return lo;
				return -1;
			}
			int pos = lo + (((hi - lo) / (arr[hi] - arr[lo])) * (x - arr[lo]));
			if (arr[pos] == x)
				return pos;
			if (arr[pos] < x)
				lo = pos + 1;
			else
				hi = pos - 1;
		}
		return -1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x = 2;
		int index = interpolationSearch(x);
		if (index != -1)
			System.out.println("Element found at index " + index);
		else
			System.out.println("Element not found.");

	}

}
