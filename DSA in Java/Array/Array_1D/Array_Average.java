package Array_1D;

import java.util.Scanner;

public class Array_Average {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		
		//for Entering Array Size
		System.out.println("Enter the user size: ");
		int n = scan.nextInt();
		int a[] = new int[n];
		
		
		// for entering array element input && and also doing sum of array.
		System.out.println("Enter the Element: ");
		int sum = 0;
		for(int i=0;i<=a.length-1;i++) {
			a[i] = scan.nextInt();
			sum = sum + a[i];
		}
		
		// for Calculate the average of array elements
		double average = (double)sum / a.length;  // a.length = total length of an array or we can write = n
		
		// For Printing Original Array
		System.out.print("Original Array: [");
		 for(int i=0;i<=a.length-1;i++) {
			 if (i != a.length-1) {
				 System.out.print(a[i] + ","); 
			 }else {
				 System.out.print(a[i]);
			 }
			 
		 }
		 System.out.println("]");
		 
		 
		 // for Printing Average of an Array
		 System.out.println("Average is: " + average);
				 
		
		scan.close();
	}

}
