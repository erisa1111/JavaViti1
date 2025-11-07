package algoritmet_sortimit;
//Java implementation of Counting Sort 

/* Te krijohet nje Array e tipit Char me elementet: 'g', 'e', 'e', 'k', 's', 'f', 'o', 'r', 'g', 'e', 'e', 'k', 's'
* Te sortohet permes Counting Sort.  */

public class Ushtrimi_21_Char {
	void sort(char arr[]) {
		int n = arr.length;
		char output[] = new char[n];
		int count[] = new int[256];
		for (int i = 0; i < 256; ++i)
			count[i] = 0;
		for (int i = 0; i < n; ++i)
			++count[arr[i]];
		for (int i = 1; i <= 255; ++i)
			count[i] += count[i - 1];
		for (int i = n - 1; i >= 0; i--) {
			output[count[arr[i]] - 1] = arr[i];
			--count[arr[i]];
		}
		for (int i = 0; i < n; ++i)
			arr[i] = output[i];
	}

	public static void main(String args[]) {
		Ushtrimi_21_Char ob = new Ushtrimi_21_Char();
		char arr[] = { 'g', 'e', 'e', 'k', 's', 'f', 'o', 'r', 'g', 'e', 'e', 'k', 's' };

		ob.sort(arr);

		System.out.print("Sorted character array is ");
		for (int i = 0; i < arr.length; ++i)
			System.out.print(arr[i]);
	}

}
