package String_Bulider_Buffer;

public class String_RepString {

    public static void main(String[] args) {

        // The string we want to check
        String s = "aabbccdde";

        // Length of the string
        int n = s.length();

        // Stores the longest length found so far
        int max = 0;

        // Temporary string to store characters one by one
        String temp = "";

        // Outer loop decides from which position the checking starts
        for (int i = 0; i <= n - 1; i++) {

            // Inner loop moves forward from the starting position
            for (int j = i; j <= n - 1; j++) {

                // Take one character from the string
                char ch = s.charAt(j);

                // Check if this character is already present in temp
                // If yes, stop because repetition is found
                if (temp.indexOf(ch) != -1) {
                    break;
                }

                // Add the character to temp
                temp = temp + ch;

                // Check if current temp length is greater than max
                // If yes, update max
                if (temp.length() > max) {
                    max = temp.length();
                }
            }
        }

        // Prints the last substring created
        System.out.println(temp);

        // Prints the maximum length without repeating characters
        System.out.println(max);
    }
}
