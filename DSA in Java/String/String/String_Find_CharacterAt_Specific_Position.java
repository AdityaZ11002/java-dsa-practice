package String;
import java.util.Scanner;

public class String_Find_CharacterAt_Specific_Position {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		// Asking the user input and position
		String inputString = scan.nextLine();
		int position = scan.nextInt();
		
		char result = inputString.charAt(position-1); // for exact position we used -1
		
		System.out.println("Character at position: " + result);
		
		scan.close();
	}
}
