package String;

import java.util.Scanner;

public class Immutable_Username_Update {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		String original = scan.nextLine();
		
		String suffix = scan.nextLine();
		
		String newUsername = original + suffix;
		
		System.out.println("Original Username: " + original);
		System.out.println("New Username: " + newUsername);
		
		scan.close();

	}

}
