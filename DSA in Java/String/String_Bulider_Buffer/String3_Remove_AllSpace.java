/*
| Code         | Result                 |
| ------------ | ---------------------- |
| `split(" ")` | Splits into words      |
| `split("")`  | Splits into characters |

 */

package String_Bulider_Buffer;
import java.util.Scanner;

public class String3_Remove_AllSpace {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter the String: ");
		String str1 = scan.nextLine();
		
		String strArr[]= str1.split(" ");  // split method used 
		String resStr = String.join("", strArr); // and after join enteir array 
		
		System.out.println("Original Stirng is: " + str1);
		System.out.println("Modified String is: " + resStr);
		
		
		scan.close();
	}

}
