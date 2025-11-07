package search_algorithms;

public class Ushtrimi_06 {

	public static int search(int arr[], int x) 
	{ 
		int n = arr.length; 
		for(int i = 0; i < n; i++) 
		{ 
			if(arr[i] == x) 
				return i; 
		} 
		return -1; 
	} 
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = { 1, 4, 8, 10, 9, 3, 5, 2, 6, 7 }; 
		int x = 2; 
		
		int result = search(arr, x); 
		if(result == -1) 
			System.out.print("Element is not present in array"); 
		else
			System.out.print("Element is present at index " + result); 

	}

}
