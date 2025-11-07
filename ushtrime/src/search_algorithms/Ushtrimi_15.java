package search_algorithms;
/* Te krijohet nje array te tipit CHAR me elementet: 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j'
 * Te percaktohet nje vlere x='b'
 * Te gjendet lokacioni permes interpolation search.*/ 
import java.util.*;

public class Ushtrimi_15 {
	static char arr1[] = new char[]{'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j'}; 
	static int interpolationSearch(char x) 
	{ 
		int lo = 0, hi = (arr1.length - 1); 
		while (lo <= hi && x >= arr1[lo] && x <= arr1[hi]) 
		{		 

			if (lo == hi) 
			{ if (arr1[lo] == x) return lo; 
			  return -1; } 
		
			
			int pos = lo + (((hi-lo) / (arr1[hi]-arr1[lo]))*(x - arr1[lo])); 
			if (arr1[pos] == x) 
				return pos; 
			if (arr1[pos] < x) 
				lo = pos + 1; 
			else
				hi = pos - 1; 
		} 
		return -1; 
	} static char arr[] = new char[]{'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j'}; 
	static int interpolationSearch1(char x) 
	{ 
		int lo = 0, hi = (arr1.length - 1); 
		while (lo <= hi && x >= arr1[lo] && x <= arr1[hi]) 
		{		 

			if (lo == hi) 
			{ if (arr1[lo] == x) return lo; 
			  return -1; } 
		
			
			int pos = lo + (((hi-lo) / (arr1[hi]-arr1[lo]))*(x - arr1[lo])); 
			if (arr1[pos] == x) 
				return pos; 
			if (arr1[pos] < x) 
				lo = pos + 1; 
			else
				hi = pos - 1; 
		} 
		return -1; 
	} 

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char x = 'b'; 
		int index = interpolationSearch(x); 
		if (index != -1) 
			System.out.println("Element found at index " + index); 
			else
			System.out.println("Element not found."); 

	}

}
