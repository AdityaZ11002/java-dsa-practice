package String_Bulider_Buffer;
import java.util.Scanner;

public class String_Find_ASCII_Value {	
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter the Character: ");
        //  Read a character from user input and read only 1st letter even we have a world
        char ch = scanner.next().charAt(0);

        //  Find the ASCII value of the character
        int asciiValue = ch;

        //  Print the ASCII value
        System.out.println("The ASCII value of '" + ch + "' is: " + asciiValue);

        scanner.close();
    }

}
