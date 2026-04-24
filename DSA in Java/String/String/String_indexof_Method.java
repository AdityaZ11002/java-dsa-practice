/**
scan.nextLine()
→ Reads a full line of input from the user (returns a String)
.charAt(0)
→ Extracts a single character from that string
Final Summary;
.charAt(0)
→ Extracts first character from user input string
(index == -1)
→ Checks if the character was not found in the string
**/

package String;
import java.util.Scanner;

public class String_indexof_Method {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter the word");
		String text = scan.nextLine();
		char ch = scan.nextLine().charAt(0);
		
		int index = text.indexOf(ch);
		
		System.out.println(index);
		
		if (index == -1) {
			System.out.println("Character not found.");
		} else {
			System.out.println("The index of the first occurrence is " + index);
		}
		
		
		scan.close();
	}

}


