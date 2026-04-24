package Array_2D;

import java.util.Scanner;

public class Array_Transpose_Matrix {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		int a[][] = new int[3][3];
		int b[][] = new int[3][3];
		
		System.out.println("Enter the Element: ");
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				a[i][j] = scan.nextInt();
			}
		}
		
		System.out.println("Original Array is: ");
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				System.out.print(a[i][j] + " ");
			}
			System.out.println();
		}
		
		
		
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				b[j][i] = a [i][j];
			}
			System.out.println();
		}
		
		System.out.println("Transpose Array is: ");
		for(int i=0;i<b.length;i++) {
			for(int j=0;j<b[i].length;j++) {
				System.out.print(b[i][j] + " ");
			}
			System.out.println();
		}
		
		
		
		scan.close();
	}

}
