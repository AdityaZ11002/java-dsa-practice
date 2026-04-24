package Array_2D;

import java.util.Scanner;

public class Jagged_2D_Array {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		int a[][]= new int[3][];
		a[0] = new int[5]; // Seperatly gaving value to the array column
		a[1] = new int[4]; // Seperatly gaving value to the array column
		a[2] = new int[3]; // Seperatly gaving value to the array column
		
		System.out.println("Enter the Element: ");
		// for input Element
		for(int i=0;i<=a.length-1;i++) {
			for(int j=0;j<=a[i].length-1;j++) {
				a[i][j] = scan.nextInt();
			}
		}
		
		System.out.println("Enter the Element: ");
		// for printing Element
		for(int i=0;i<=a.length-1;i++) {
			for(int j=0;j<=a[i].length-1;j++) {
				System.out.print(a[i][j] + " ");
			}
			System.out.println();
		}

		scan.close();
	}

}
