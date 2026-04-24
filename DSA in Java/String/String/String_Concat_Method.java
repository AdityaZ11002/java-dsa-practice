package String;

import java.util.Scanner;

public class String_Concat_Method {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);

        //  Ask user for input string
		System.out.println("Enter the firstname: ");
        String firstName = scanner.nextLine();
        System.out.println("Enter the lastname: ");
        String lastName = scanner.nextLine();

        // Concatenate the strings
        String fullName = firstName.concat(lastName);

        // Print the concatenated result
        System.out.println("The full name is " + fullName + ".");

        scanner.close();

	}

}
