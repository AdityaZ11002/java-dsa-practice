package String;

import java.util.Scanner;

public class String_Extract_Substring {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		String inputString = scan.nextLine();
		int start = scan.nextInt();
		int end = scan.nextInt();
		
		String res = inputString.substring(start, end);
		
		System.out.println("Substring is: " + res);
		
		
		scan.close();
	}
}
