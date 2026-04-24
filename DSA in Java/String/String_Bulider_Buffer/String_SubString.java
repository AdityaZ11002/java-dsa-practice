package String_Bulider_Buffer;

public class String_SubString {

    public static void main(String[] args) {

        // Original string from which substrings will be generated
        String s = "KodNest";

        // Stores the length of the string (7)
        int n = s.length();

        // Outer loop:
        // Controls the starting index of the substring
        for (int i = 0; i <= n - 1; i++) {

            // Temporary string to build substrings
            // Reset for each new starting index
            String temp = "";

            // Inner loop:
            // Controls the ending index of the substring
            // Starts from 'i' and goes till the last character
            for (int j = i; j <= n - 1; j++) {

                // Append the current character to temp
                // This gradually builds the substring
                temp = temp + s.charAt(j);

                // Print the current substring
                System.out.println(temp);
            }
        }
    }
}
