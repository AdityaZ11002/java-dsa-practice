package String;
import java.util.Scanner;

public class Creating_and_Displaying_Strings {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		String input = scan.nextLine();
		String str1 = input;
		String str2 = new String(input);
		
		System.out.println("Enter a line of Text: String created using double quotes: " + str1);
		System.out.println("String Created using new keyword: " + str2);
		
		System.out.println("Are the two String equal by '==' " + (str1 ==  str2));
		System.out.println("Are the two Strings equal by 'equa()' " + str1.equals(str2));
		
		
		scan.close();
	}

}
