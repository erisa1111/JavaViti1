package ushtrime1;

import java.util.*;
public class bubble {
	public static void bubble_sort(int arr[]) {
		boolean sortsomething=true;
		while (sortsomething) {
		for (int i=0; i<arr.length-1; i++) {
			sortsomething=false;
			if(arr[i]>arr[i+1]) {
				sortsomething=true;
				int temp=arr[i];
				arr[i]=arr[i+1];
				arr[i+1]=temp;
			}
		}}
	}
	public static void merge(int [] arr) {
		int gjatesia = arr.length;
		if(gjatesia<2) {
			System.out.println("alredy divided! Length is less than 2.");
		}
		int mid= gjatesia/2;
		int[] leftside;
		int[] rightside;
		if(gjatesia>2) {
			mid=gjatesia/2;
			 //leftside = new int [mid];
			 //rightside= new int[gjatesia-mid];
		}
		System.out.println("pjesa e majte:");
		for(int i=0; i<mid ;i++) {
			leftside =new int [mid];
			leftside[i]=arr[i];
			System.out.print(leftside[i]+" ");
			
		}
		System.out.println("\npjesa e djathte:");
		for(int i=mid; i<gjatesia; i++) {
			rightside = new int[gjatesia-mid];
			rightside[i-mid]= arr[i];
			System.out.print(rightside[i-mid]+" ");
		}
		//merge(leftside);
		//merge(rightside);
	}

	public static void main(String[] args) {
		int[] arry1= {1,23,4,5,6,75,3,2,9};
		/*Random rand = new Random();
		int[] arry= new int[10];
		for (int i=0; i<arry.length; i++) {
			arry[i]=rand.nextInt(100);
		}
		
		System.out.println("array before bubble sort: ");
		for (int i=0; i<arry1.length; i++) {
			System.out.print(arry1[i]+" ");
		}
		bubble_sort(arry1);
		
		System.out.println("\narray after bubble sort: ");
		for(int i=0; i<arry1.length; i++) {
			System.out.print(arry1[i]+" ");
		}*/
		merge(arry1);
		

	}

}
