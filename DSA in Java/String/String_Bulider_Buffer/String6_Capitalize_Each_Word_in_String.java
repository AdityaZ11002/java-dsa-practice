package String_Bulider_Buffer;
import java.util.Scanner;

public class String6_Capitalize_Each_Word_in_String {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter the String: ");
		String Str = scan.nextLine();
		
		// split string into words
		String words[] = Str.split(" "); // in this we are collecting single single word
		String res = "";
		
		for (int i=0;i<words.length;i++) {
			String word = words[i];
			if(word.length()>0) { //Only process valid words , Skip empty strings
				String capWord = word.substring(0,1).toUpperCase() + word.substring(1).toLowerCase();
				res += capWord;
			}
			
			// Adding Sapce int the word (Exact afer the last word)
			if (i < words.length-1) { // words.length-1 => total length of word -1
				res = res + " ";
			}
		}
		
		System.out.println(res);
		
		
		scan.close();
	}
}


              // OR


//package String_Bulider_Buffer;
//import java.util.Scanner;
//
//public class String6_Capitalize_Each_Word_in_String {
//    public static void main(String[] args) {
//        Scanner scan = new Scanner(System.in);
//
//        System.out.println("Enter the String: ");
//        String Str = scan.nextLine();
//
//        // split string into words (handles multiple spaces)
//        String words[] = Str.split("\\s+"); // splits string into words using one or more spaces (handles multiple spaces)
//        String res = "";
//
//        for (int i = 0; i < words.length; i++) {
//            String word = words[i];
//            // Capitalize first letter + lowercase remaining
//            String capWord = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
//            res = res + capWord;
//
//            // add space except after last word
//            if (i < words.length - 1) {
//                res = res + " ";
//            }
//        }
//
//        System.out.println(res);
//
//        scan.close();
//    }
//}
