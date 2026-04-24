package String;

public class Main1_StringImmutabilityDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = "Ajay";
		System.out.println(s1);
		
		// once we make Immutable String it cannot be change
		s1.concat("Kumar");
		System.out.println(s1);
		
		// Possible because one more object is created and s1 is assigmenting to it 
		String s2 = s1.concat(" Kumar");
		System.out.println(s2);
		
	}
}
