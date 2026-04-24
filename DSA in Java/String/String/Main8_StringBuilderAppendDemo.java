package String;

import java.util.Scanner;

public class Main8_StringBuilderAppendDemo {

	public static void main(String[] args) {
		
		Scanner scan =new Scanner(System.in);
		
		System.out.println("Enter the 1st String: ");
		String s1 = scan.next();
		
		System.out.println("Enter the 2nd String: ");
		String s2 = scan.next();
		
		System.out.println("Enter the 3rd String: ");
		String s3 = scan.next();
		
		StringBuilder sb = new StringBuilder(); // we create an empty StringBuilder object called sb.
		
		sb.append(s1); // sb now contains "a".
		System.out.println(sb); // a
		
		sb.append(s2); // sb doesn't reset; it adds "b" to what it already had. Now it's "ab"
		System.out.println(sb); // ab
		
		sb.append(s3); //  It adds "c". Now the final result is "abc".
		System.out.println(sb); // abc
		
		System.out.println(sb); // abc
		
		System.out.println(s1); // a
		System.out.println(s2); // b
		System.out.println(s3); // c
		
		
		scan.close();
	}

}
