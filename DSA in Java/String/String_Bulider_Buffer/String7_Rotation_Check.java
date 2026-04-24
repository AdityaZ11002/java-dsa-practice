package String_Bulider_Buffer;
import java.util.Scanner;

public class String7_Rotation_Check {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // TODO: Ask user for input strings
        System.out.println("Enter first string:");
        String str1 = scanner.nextLine();

        System.out.println("Enter second string:");
        String str2 = scanner.nextLine();

        // TODO: Check if the second string is a rotation of the first
        boolean isRotation = false;

        if (str1.length() == str2.length()) {
            String combined = str1 + str1;

            if (combined.contains(str2)) {
                isRotation = true;
            }
        }

        // TODO: Print result
        if (isRotation) {
            System.out.println("The string '" + str2 + "' is a rotation of '" + str1 + "'.");
        } else {
            System.out.println("The string '" + str2 + "' is NOT a rotation of '" + str1 + "'.");
        }

        scanner.close();
    }
}
