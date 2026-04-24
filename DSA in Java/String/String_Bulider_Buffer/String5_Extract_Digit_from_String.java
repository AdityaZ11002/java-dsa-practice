package String_Bulider_Buffer;
import java.util.Scanner;


public class String5_Extract_Digit_from_String {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter the String: ");
		String str1 = scan.nextLine();
		
		String resStr = ""; // here every thing we are giving in character ex.a2s3d4) that why we are collecting in String as a digit not a number
		
		for(int i=0;i<str1.length();i++) {
			char ch = str1.charAt(i);
			if(ch >= '0' && ch <= '9') { // OR. if(Character.isDigit(ch))
				resStr = resStr+ch;
			}
		}
		
		System.out.println("Extracted Digits are: " + resStr);
		

		scan.close();

	}

}
