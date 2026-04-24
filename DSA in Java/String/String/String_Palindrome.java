package String;
import java.util.Scanner;

public class String_Palindrome {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter the String: ");
		String str = scan.next();
		
		char chararr[] = str.toCharArray();          // toCharArray()=gives all characters AND  charAt(0)=gives one character
		
		char revarr[] = new char[chararr.length];    // it is empty array to store reverse char for later comparision.  Now it look like this [' ', ' ', ' ', ' ', ' ']   // empty array
		
		int j=chararr.length-1;                      //  here we assiging last original length to the j.
		for(int i=0;i<chararr.length;i++) {
			revarr[j] = chararr[i];                  // here we collecting original char to reverse char in revarr. By assign  operator
			j--;                                     // Decreasing the value of j
		}
		
		String revstr = new String(revarr);
		if(str.equals(revstr)) {
			System.out.println(str + " is a Palindrome" );
		} else {
			System.out.println(str + " is not Palindrome");
		}
		
		
	
		scan.close();
	}

}
