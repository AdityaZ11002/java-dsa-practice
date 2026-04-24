package String;
import java.util.Scanner;

public class String_charAt_Method {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		String text = scan.nextLine();
		int index = scan.nextInt();
		
		if(index >= 0 || index < text.length()) {
			System.out.println("The character at index " + index + " is " + text.charAt(index) + ".");
		} else {
			System.out.println("Invalid index.");
		}
		
		//  OR	
		System.out.println();
		System.out.println(text.charAt(index));
			
				
		scan.close();
	}

}
