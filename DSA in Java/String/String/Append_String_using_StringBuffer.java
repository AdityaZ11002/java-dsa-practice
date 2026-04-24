package String;
import java.util.Scanner;

public class Append_String_using_StringBuffer {
	public static void main(String[] args) {	
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter : ");
		String s1 = scan.nextLine();
		String s2 = scan.nextLine();
		String s3 = scan.nextLine();
		
//		System.out.println(s1 + s2 + s3);
		
		StringBuffer sb = new StringBuffer();
		sb.append(s1);
		sb.append(s2);
		sb.append(s3);
//		sb.append(s1).append(s2).append(s3);   // or 
		
		System.out.println("The concatenated string is " + sb.toString() + ".");
		
		scan.close();
	}

}
