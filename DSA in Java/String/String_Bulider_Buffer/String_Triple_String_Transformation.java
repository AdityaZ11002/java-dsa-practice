package String_Bulider_Buffer;

import java.util.Scanner;

public class String_Triple_String_Transformation {
	public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // TODO: Read three words from user
        System.out.println("Enter 1st String: ");
        String word1 = scanner.nextLine();
        System.out.println("Enter 2nd String: ");
        String word2 = scanner.nextLine();
        System.out.println("Enter 3rd String: ");
        String word3 = scanner.nextLine();

        // TODO: Replace vowels in the first word
        word1 = word1.replaceAll("[aeiouAEIOU]", "%");

        // TODO: Replace consonants in the second word
        word2 = word2.replaceAll("[b-df-hj-np-tv-zB-DF-HJ-NP-TV-Z]", "#");

        // TODO: Convert the third word to uppercase
        word3 = word3.toUpperCase();

        // TODO: Concatenate the transformed words and print the result
        System.out.println(word1 + word2 + word3);

        scanner.close();
    }
}
