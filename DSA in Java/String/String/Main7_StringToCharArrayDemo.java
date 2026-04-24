package String;


//Difference from charAt() ?
//=>charAt(index): Use this if you only need one specific letter (like the first letter of a name).
//=>.toCharArray(): Use this if you need to work with all the letters or change the content. 

public class Main7_StringToCharArrayDemo {

	public static void main(String[] args) {
		
		String str = "KodNest Technologies";
		
		char ch[]= str.toCharArray(); // Convert the String to a Character Array
		System.out.println(ch[3]);
		
		System.out.println();
		
		for(char cr : ch) {
			System.out.println(cr);
		}
		
		System.out.println();
		System.out.println();
		
		for(char cr : ch) {
			System.out.print(cr + " ");
		}
		
		System.out.println();
		System.out.println();
		
		System.out.println(str.charAt(3));

	}

}
