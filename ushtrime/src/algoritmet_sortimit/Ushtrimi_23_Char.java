package algoritmet_sortimit;
//Java implementation of ShellSort 

/* Te krijohet nje Array e tipit Char me elementet: 'g', 'e', 'e', 'k', 's', 'f', 'o', 'r', 'g', 'e', 'e', 'k', 's'
* Te sortohet permes Shell Sort.  */
public class Ushtrimi_23_Char {
	static void printArray(char arr[]) 
	{ 
		int n = arr.length; 
		for (int i=0; i<n; ++i) 
			System.out.print(arr[i] + " "); 
		System.out.println(); 
	} 
	int sort(char arr[]) 
	{ 
		int n = arr.length; 
		for (int gap = n/2; gap > 0; gap /= 2) 
		{ 
			for (int i = gap; i < n; i += 1) 
			{ 
				char temp = arr[i]; 
				int j; 
				for (j = i; j >= gap && arr[j - gap] > temp; j -= gap) 
					arr[j] = arr[j - gap]; 
				arr[j] = temp; 
			} 
		} 
		return 0; 
	} 

	public static void main(String args[]) 
	{ 
		char arr[] = {'g', 'e', 'e', 'k', 's', 'f', 'o', 'r', 'g', 'e', 'e', 'k', 's'}; 
		System.out.println("Array before sorting"); 
		printArray(arr); 

		Ushtrimi_23_Char ob = new Ushtrimi_23_Char(); 
		ob.sort(arr); 

		System.out.println("Array after sorting"); 
		printArray(arr); 
	} 

}
