package String;
import java.util.Scanner;

public class String_Checkif_String_Contain_Substring {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		String mainStr = scan.nextLine();
		String subStr = scan.nextLine();
		
		if (mainStr.contains(subStr)) {
			System.out.println("Yes Contain SubString");
		} else {
			System.out.println("Not Contain SubString");
		}
		
		scan.close();
		
	}

}
