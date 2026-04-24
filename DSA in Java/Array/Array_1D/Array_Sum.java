package Array_1D;

import java.util.Scanner;

public class Array_Sum {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the Element: ");
        int arr[] = new int[5];
        for(int i = 0; i <= arr.length-1; i++) {
            arr[i] = scanner.nextInt();
        }

        int sum = 0;
        for(int i = 0; i <= arr.length-1; i++) {
            sum = sum + arr[i];
        }

        System.out.print("Array: [");
        for(int i=0;i<=arr.length-1;i++) {
        	if (i != arr.length-1) { // or (i<arr.length-1)
        		System.out.print(arr[i] + ",");
        	} else {
        		System.out.print(arr[i]);
        	} 
        }
        System.out.println("]");
        System.out.println("Sum: " + sum);

        scanner.close();
    }
}
