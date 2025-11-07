package algoritmet_sortimit;
//Java program for implementation of Insertion Sort 

/* Te krijohet nje Array e tipit Char me elementet: 'g', 'e', 'e', 'k', 's', 'f', 'o', 'r', 'g', 'e', 'e', 'k', 's'
* Te sortohet permes Insertion Sort.  */
public class Ushtrimi_17_Char {
	void sort(char arr[]) {
		int n = arr.length;
		for (int i = 1; i < n; ++i) {
			char key = arr[i];
			int j = i - 1;
			while (j >= 0 && arr[j] > key) {
				arr[j + 1] = arr[j];
				j = j - 1;
			}
			arr[j + 1] = key;
		}
	}

	static void printArray(char arr[]) {
		int n = arr.length;
		for (int i = 0; i < n; ++i)
			System.out.print(arr[i] + " ");

		System.out.println();
	}

	public static void main(String args[]) {
		char arr[] = { 'g', 'e', 'e', 'k', 's', 'f', 'o', 'r', 'g', 'e', 'e', 'k', 's' };

		Ushtrimi_17_Char ob = new Ushtrimi_17_Char();
		ob.sort(arr);

		printArray(arr);
	}

}
