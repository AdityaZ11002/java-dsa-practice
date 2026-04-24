package String_Bulider_Buffer;
import java.util.Scanner;

public class String1_Count_Vowels {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // TODO: Ask user for input string
        System.out.println("Enter a string:");
        String str = scanner.nextLine();

        // TODO: Count vowels in the string (both uppercase and lowercase)
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            ch = Character.toLowerCase(ch);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }

        // TODO: Print the original string and the count of vowels
        System.out.println("Original String: " + str);
        System.out.println("Number of vowels: " + count);

        scanner.close();
    }
}

