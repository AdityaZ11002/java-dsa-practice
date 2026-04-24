package Array_1D;

import java.util.Scanner;

public class Array_Maximum_Value {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		//for Entering Array Size
		System.out.println("Enter the user size");
		int n = scan.nextInt();
		int arr[] = new int[n];
		
		// For entering array elements
		System.out.println("Enter the Elements");
		for(int i=0;i<=arr.length-1;i++) {
			arr[i] = scan.nextInt();
		}
		
		// For Printing Original Array
		 System.out.print("Original Array: [");
		 for(int i=0;i<=arr.length-1;i++) {
			 if (i != arr.length-1) {
				 System.out.print(arr[i] + ","); 
			 }else {
				 System.out.print(arr[i]);
			 }
			 
		 }
		 System.out.println("]");
		 
		// For finding and printing maximum element
		 System.out.print("Maximum element in the array is: ");
		 int max = arr[0];  // OR 0
		 for(int i=0;i<=arr.length-1;i++) {
			 if(arr[i] > max) {
				 max = arr[i];
			 }
		 }
		 System.out.print(max);
		 

		 scan.close();
	}

}
