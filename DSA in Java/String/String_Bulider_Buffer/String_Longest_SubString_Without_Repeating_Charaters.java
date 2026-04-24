package String_Bulider_Buffer;
import java.util.Scanner;

public class String_Longest_SubString_Without_Repeating_Charaters {
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        // TODO: Ask user for input string
	        System.out.println("Enter the string:");
	        String str = sc.nextLine();

	        // TODO: Find the length of the longest substring without repeating characters
	        int maxLength = 0;   // stores the final answer

	        // Start from each character
	        for (int i = 0; i < str.length(); i++) {

	            String temp = "";   // temporary substring

	            // Build substring from current position
	            for (int j = i; j < str.length(); j++) {

	                char ch = str.charAt(j);

	                // If character already exists, stop
	                if (temp.indexOf(ch) != -1) {
	                    break;
	                }

	                // Add character to temporary string
	                temp = temp + ch;

	                // Update maximum length
	                if (temp.length() > maxLength) {
	                    maxLength = temp.length();
	                }
	            }
	        }

	        // TODO: Print the length
	        System.out.println("The length of the longest substring without repeating characters is: " + maxLength);
	        
	        
	        sc.close();
	}
}
