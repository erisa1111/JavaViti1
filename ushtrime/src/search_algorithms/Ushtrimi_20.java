package search_algorithms;
/* Te krijohet nje array te tipit CHAR me elementet: 'a', 'd', 'h', 'j', 'i', 'c', 'e', 'b', 'f', 'g'
 * Te percaktohet nje vlere x='b'
 * Te gjendet lokacioni permes Binary Search - interpolation search.*/

public class Ushtrimi_20 {
	static char arr[] = new char[] { 'a', 'd', 'h', 'j', 'i', 'c', 'e', 'b', 'f', 'g' };

	static int interpolationSearch(char x) {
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
		char x = 'b';
		int index = interpolationSearch(x);
		if (index != -1)
			System.out.println("Element found at index " + index);
		else
			System.out.println("Element not found.");
	}

}
