package Array_1D;

import java.util.Scanner;

public class Array_Reverse {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //for Entering Array Size
        System.out.println("Enter the Array Size: ");
        int size=scanner.nextInt();
        int arr[] = new int[size];
        
        
     // For entering array elements
        System.out.println("Enter the Element: ");
        for(int i = 0; i <= arr.length-1; i++) {
            arr[i] = scanner.nextInt();
        }
        
        
        // For Printing Original Array
        System.out.print("Original Array: [");
        for(int i=0;i<=arr.length-1;i++) {
        	if (i != arr.length-1) {
        		System.out.print(arr[i] + ",");
        	} else {
        		System.out.print(arr[i]);
        	} 
        }
        System.out.println("]");
        
        
        // for Printing reverse Array 
        System.out.print("Reverse Array: [");
        for(int i=arr.length-1;i>=0;i--) {
        	if(i>0) {
        		System.out.print(arr[i] + ",");
        	} else {
        		System.out.print(arr[i]);
        	}
        }
        System.out.println("]");

        scanner.close();
    }
}

