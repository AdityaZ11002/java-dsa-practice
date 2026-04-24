 package Array_2D;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		int a[][] = new int[3][5];
		
		System.out.println("Enter the Element: ");
		//for input Element
		for (int i=0;i<=a.length-1;i++) {
			for (int j=0;j<=a[i].length-1;j++) {
				a[i][j]= scan.nextInt();
			}
		}
		
		System.out.println("Element are: ");
		
		// for Printing Element
		for (int i=0;i<=a.length-1;i++) {
			for (int j=0;j<=a[i].length-1;j++) {
				System.out.print(a[i][j] + " ");
			}
			System.out.println();
		}
		
		scan.close();
	}

}
