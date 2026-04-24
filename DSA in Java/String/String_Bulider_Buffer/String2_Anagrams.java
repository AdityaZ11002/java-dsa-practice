/*
An anagram is when two strings contain the same characters with the same frequency, but arranged in a different order.
 */


package String_Bulider_Buffer;
import java.util.Arrays;
import java.util.Scanner;

public class String2_Anagrams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		
		// first we create user input String
		System.out.println("Enter First String: ");
		String str1 = scan.nextLine();
		
		System.out.println("Enter Second String: ");
		String str2 = scan.nextLine();
		
		// that String convert to Array 
		char arr1[] = str1.toCharArray();
		char arr2[] = str2.toCharArray();
		
		// After we sorted to this array
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		
		// and again converted into Sting 
		String sortedStr1 = new String(arr1);
		String sortedStr2 = new String(arr2);
		
		// Then with the help of equals Method we compare boh the String & that how we get Anagrams
		
		System.out.println(sortedStr1.equals(sortedStr2)); // this will gave us direct true or false 
		
		if (sortedStr1.equals(sortedStr2)) {
			System.out.println("Anagram");
		} else {
			System.out.println("not a anagram");
		}
		
		scan.close();
	}

}
