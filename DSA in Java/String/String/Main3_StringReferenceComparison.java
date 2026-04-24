package String;

public class Main3_StringReferenceComparison {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = "Java"; //It is stored in the Constant Pool (CP).
		String s2 = "Java";
		
		String s3 = new String("Java");  // It is stored in the non Constant Pool (CP).
		String s4 = new String("Java");
		
		if(s1 == s2) {
			System.out.println("Reference are equal");
		} else {
			System.out.println("Reference are not equal");
		}
		
		
		
		if(s2 == s4) {
			System.out.println("Reference are equal");
		} else {
			System.out.println("Reference are not equal");
		}
		
		
		
		if(s1 == s3) {
			System.out.println("Reference are equal");
		} else {
			System.out.println("Reference are not equal");
		}
		
	}

}
