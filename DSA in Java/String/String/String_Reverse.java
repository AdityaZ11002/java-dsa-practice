/*
🔹 Key Difference
Concept  	Value	 Meaning
.length  	4	     Total elements
.length-1	3	     Last index
 */

package String;
import java.util.Scanner;

public class String_Reverse {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter the String: ");
		String str = scan.next();
		
		char chararr[] = str.toCharArray();
		
		char revarr[] = new char[chararr.length]; // Creates a new array of the same size
		
		
		 int j = chararr.length-1;
		for(int i=0;i<chararr.length;i++) {
			revarr[j] = chararr[i];
			j--;
		}
		
		String revStr = new String(revarr);
		System.out.println("Reverse String is: " + revStr);
		
		// OR
		
		System.out.println("Reverse String is: " + new String(revarr));

		
		scan.close();
	}
}
