package String_Bulider_Buffer;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class String_RegexString_Validator {
	public static void main(String[] args) {
		
		String input = "Kidnest12345";
		
		// Create reg exp rule
		
		Pattern pattern = Pattern.compile("^[A-Za-z0-9]+$");
		
		Matcher matcher = pattern.matcher(input);
		
		if(matcher.matches()) {
			System.out.println("Valid string");
		}
		else {
			System.out.println("Invalid String");
		}
	}

}
