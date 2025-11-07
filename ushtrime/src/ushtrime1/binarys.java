package ushtrime1;

public class binarys {
	public static int binary_search(int[] arr, int l, int r, int x) {
		/*if (r > l) {
			int mid = l + (r - l) / 2;

			if (arr[mid] == x) {
				return mid;
			}
			if (arr[mid] > x)
				return binary_search(arr, l, mid - 1, x);
			return binary_search(arr, mid + 1, r, x);
		}
		return -1;*/
		
		if (r >= l) {
			int mid = (l +r) / 2;
			if (arr[mid] == x)
				return mid;
			if (arr[mid] > x)
				return binary_search(arr, l, mid - 1, x);
			return binary_search(arr, mid + 1, r, x);
		}
		return -1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 1, 5, 4, 3, 10, 8, 7, 9 };
		System.out.println(binary_search(arr, 0, arr.length - 1, 4));
	}

}
