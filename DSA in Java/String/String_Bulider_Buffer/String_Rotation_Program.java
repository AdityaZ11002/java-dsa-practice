package String_Bulider_Buffer;

import java.util.Scanner;

public class String_Rotation_Program {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter the 1st String : ");
		String str1 = scan.next();
		
		System.out.println("Enter the 2nd String: ");
		String str2 = scan.next();
		
		String combinedStr = str1; // OR str1+str1
		
		if(combinedStr.contains(str2)) {
			System.out.println("The String " + str2 + " is a rotation of " + str1);
		} else {
			System.out.println("The String " + str2 + " is not a rotation of " + str1);
		}
		
		scan.close();
	}

}
