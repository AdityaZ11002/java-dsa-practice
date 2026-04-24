package Array_1D;

import java.util.Scanner;

public class Array_SumofEvenNumber {
	public static void main(String[] args) {
		Scanner scan =new Scanner(System.in);
		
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
		 
		 // CalCulate sum of even numbers
		 int sum = 0;
		 for(int i=0;i<=arr.length-1;i++) {
			 if (arr[i] % 2 == 0) {
				 sum =sum + arr[i];
			 }
		 }
		
		// Printing the sum of even numbers
		 System.out.println("Sum of Even Number is: " + sum);
		
		
		
		scan.close();
	}
}
