package String;
import java.util.Scanner;

public class String_ConvertTo_Uppercase_and_Lowercase {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Asking user for input string
        String input = scanner.nextLine();

        // Convert to uppercase
        String upper = input.toUpperCase();

        // Convert to lowercase
        String lower = input.toLowerCase();

        // Print converted strings
        System.out.println("Uppercase: " + upper);
        System.out.println("Lowercase: " + lower);

        scanner.close();
    }
}
