package Array_2D;

import java.util.Scanner;

public class Array_Sum_Of_Row_Minimums {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		
		System.out.println("Enter the Row Element");
		int row = scan.nextInt();
		System.out.println("Enter the Column Element");
		int cols = scan.nextInt();
		
		int arr[][] = new int[row][cols];
		
		
		System.out.println("Enter the Array Element: ");
		for(int i=0;i<row;i++) {
			for (int j=0;j<cols;j++) {
				arr[i][j] = scan.nextInt();
			}
		}
		
		System.out.println("Original Array: ");
		for(int i=0;i<row;i++) {
			for (int j=0;j<cols;j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
		
		int sum = 0;
		for(int i=0;i<row;i++) {
			int min = arr[i][0];
			for(int j=0;j<cols;j++) {
				if (arr[i][j] < min) {
					min = arr [i][j];
				}
			}
			System.out.println("Minium of row " + (i + 1) + ": " + min);
			sum += min;
	    }			
		System.out.println("Sum of row " +sum);

		
		scan.close();

	}

}















