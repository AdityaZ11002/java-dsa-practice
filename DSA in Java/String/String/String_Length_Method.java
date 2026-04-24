package String;

import java.util.Scanner;

public class String_Length_Method {

	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // 1. Ask user for input string
        String inputString = scanner.nextLine(); 
        
        // 2. Print the length
        int length = inputString.length();
        System.out.println("The length of the string is " + length + ".");
        
        scanner.close();
    }

}
