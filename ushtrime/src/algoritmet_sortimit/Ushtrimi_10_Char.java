package algoritmet_sortimit;
//Liang - Faqe 913 - Listing 23.8 - QuickSort.java

/* Te krijohet nje Array e tipit Char me elementet: 'g', 'e', 'e', 'k', 's', 'f', 'o', 'r', 'g', 'e', 'e', 'k', 's'
* Te sortohet permes QuickSort.  */
public class Ushtrimi_10_Char {
	public static void quickSort(double[] list) {
		quickSort(list, 0, list.length - 1);
	}

	public static void quickSort(double[] list, int first, int last) {
		if (last > first) {
			int pivotIndex = partition(list, first, last);
			quickSort(list, first, pivotIndex - 1);
			quickSort(list, pivotIndex + 1, last);
		}
	}

	public static int partition(double[] list, int first, int last) {
		double pivot = list[first];
		int low = first + 1;
		int high = last;

		while (high > low) {
			while (low <= high && list[low] <= pivot)
				low++;

			while (low <= high && list[high] > pivot)
				high--;

			if (high > low) {
				double temp = list[high];
				list[high] = list[low];
				list[low] = temp;
			}
		}

		while (high > first && list[high] >= pivot)
			high--;

		if (pivot > list[high]) {
			list[first] = list[high];
			list[high] = pivot;
			return high;
		}

		else {
			return first;
		}
	}

	public static void main(String[] args) {
		double[] list = new double[] { 1.2, 3.5, 4.1, 27.12, 12.25, 9 };
		quickSort(list);
		for (int i = 0; i < list.length; i++)
			System.out.print(list[i] + " ");
	}

}
