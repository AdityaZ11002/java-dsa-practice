package String_Bulider_Buffer;
import java.util.Scanner;

public class String4_Character_Frequency_Count {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        // TODO: Ask user for input string
        System.out.println("Enter the string:");
        String str = scan.nextLine();

        // TODO: Count character frequencies
        System.out.println("Character Frequencies:");

        // First Loop . in this we convert int char , and then check both index is same or not . if same then not Skip and if not same then Skip
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i); //  0 = h , 1=e , 2=l , 3=l , 4=o 
            // Skip already processed characters
            if (str.indexOf(ch) != i) {  // EX= 0!=0 , 1!=1 ,2!=2 , 2!=3 , 3!=4
                continue; // Skip letter
            }

            // Second Loop . In this we are going to check 'ch' value for hold String if Match then ++.
            int count = 0;
            for (int j = 0; j < str.length(); j++) {
                if (ch == str.charAt(j)) { 
                    count++; 
                }
            }

            // TODO: Print the results
            System.out.println(ch + ": " + count);
        }

        scan.close();
    }
}


/*
OutPut=>
Enter the string:
hello
Character Frequencies:
h: 1
e: 1
l: 2
o: 1
*/
