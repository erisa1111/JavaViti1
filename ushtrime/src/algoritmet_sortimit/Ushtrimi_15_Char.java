package algoritmet_sortimit;
//Java program for implementation of Selection Sort 

/* Te krijohet nje Array e tipit Char me elementet: 'g', 'e', 'e', 'k', 's', 'f', 'o', 'r', 'g', 'e', 'e', 'k', 's'
* Te sortohet permes Selection Sort.  */

public class Ushtrimi_15_Char {
	void sort(char arr[]) {
		int n = arr.length;
		for (int i = 0; i < n - 1; i++) {
			int min_idx = i;
			for (int j = i + 1; j < n; j++)
				if (arr[j] < arr[min_idx])
					min_idx = j;

			char temp = arr[min_idx];
			arr[min_idx] = arr[i];
			arr[i] = temp;
		}
	}

	void printArray(char[] arr) {
		int n = arr.length;
		for (int i = 0; i < n; ++i)
			System.out.print(arr[i] + " ");
		System.out.println();
	}

	public static void main(String args[]) {
		Ushtrimi_15_Char ob = new Ushtrimi_15_Char();
		char arr[] = { 'g', 'e', 'e', 'k', 's', 'f', 'o', 'r', 'g', 'e', 'e', 'k', 's' };
		ob.sort(arr);
		System.out.println("Sorted array");
		ob.printArray(arr);
	}

}
