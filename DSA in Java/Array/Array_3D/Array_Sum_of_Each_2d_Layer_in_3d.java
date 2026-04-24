package Array_3D;

import java.util.Scanner;

public class Array_Sum_of_Each_2d_Layer_in_3d {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		int depth = scan.nextInt();
		int rows = scan.nextInt();
		int cols = scan.nextInt();
		
		int arr[][][] = new int[depth][rows][cols];
		
		for(int d=0;d<arr.length;d++) {
			for(int i=0;i<arr[d].length;i++) {
				for(int j=0;j<arr[d][i].length;j++) {
					arr[d][i][j] = scan.nextInt();
				}
			}
		}
		
		
		
		
		
		
		
		
		
		
		
		scan.close();
	}

}
