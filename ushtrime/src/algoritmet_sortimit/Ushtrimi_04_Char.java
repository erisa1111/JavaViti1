package algoritmet_sortimit;

/* Te krijohet nje Array e tipit Char me elementet: 'g', 'e', 'e', 'k', 's', 'f', 'o', 'r', 'g', 'e', 'e', 'k', 's'
 * Te sortohet permes BubbleSort.  */
public class Ushtrimi_04_Char {
	public static void bubbleSort(char[] list) {
		boolean needNextPass = true;

		for (int k = 1; k < list.length && needNextPass; k++) {
			needNextPass = false;
			for (int i = 0; i < list.length - k; i++) {
				if (list[i] > list[i + 1]) {
					char temp = list[i];
					list[i] = list[i + 1];
					list[i + 1] = temp;

					needNextPass = true;
				}
			}
		}
	}

	/** A test method */
	public static void main(String[] args) {
		char[] list = { 'g', 'e', 'e', 'k', 's', 'f', 'o', 'r', 'g', 'e', 'e', 'k', 's' };
		bubbleSort(list);
		for (int i = 0; i < list.length; i++)
			System.out.print(list[i] + " ");
	}

}
