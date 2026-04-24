package String;
import java.util.Scanner;

public class String_substring_Method {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		String str = scan.nextLine();
		 int start = scan.nextInt();
		 int end = scan.nextInt();
		 
		 
		if(start >= 0 && end <= str.length() && start < end) {
			System.out.println("The substring is " + str.substring(start,end) );
		} else {
			System.out.println("Invaild indices.");
		}
		
		scan.close();
	}
}
