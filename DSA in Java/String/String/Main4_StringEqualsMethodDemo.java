package String;

public class Main4_StringEqualsMethodDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = "Java";
		String s2 = "Java";
		
		String s3 = new String("Java");
		String s4 = new String("Java");
		
		String s5 =new String("JAVA");
		
		if(s1.equals(s2)) {
			System.out.println("Value are equal");
		} else {
			System.out.println("Value are not equal");
		}
		
		
		
		if(s3.equals(s4)) {
			System.out.println("Value are equal");
		} else {
			System.out.println("Value are not equal");
		}
		
		if(s1.equals(s3)) {
			System.out.println("Value are equal");
		} else {
			System.out.println("Value are not equal");
		}
		
		
		
		if(s1.equals(s5)) {
			System.out.println("Value are equal");
		} else {
			System.out.println("Value are not equal");
		}
	}

}
