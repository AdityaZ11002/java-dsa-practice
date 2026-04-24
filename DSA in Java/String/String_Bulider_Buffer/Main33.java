package String_Bulider_Buffer;
import java.util.Scanner;

public class Main33 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String str = scan.nextLine();

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {

            if (str.charAt(left) != str.charAt(right)) {
                System.out.println(str + " is not a palindrome");
                scan.close();   // close scanner before exiting
                return;
            }

            left++;
            right--;
        }

        System.out.println(str + " is a palindrome");

        scan.close();   // close scanner for palindrome case
    }
}
