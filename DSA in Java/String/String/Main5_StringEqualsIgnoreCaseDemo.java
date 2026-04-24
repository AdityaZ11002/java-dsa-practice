package String;

public class Main5_StringEqualsIgnoreCaseDemo {

	public static void main(String[] args) {
		
		String s1 = "om";
//		String s2 = new String("oM");
		String s2 = new String("OM  ");
		
		// this method is used ignore the case sensitive
		if(s1.equalsIgnoreCase(s2)) {
			System.out.println("Value are equal");
		} else {
			System.out.println("Value are not equal");
		}

	}

}
