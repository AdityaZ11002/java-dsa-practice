package String;

public class Main6_StringMethodsDemo {

	public static void main(String[] args) {
		
		String str = "KodNest Technologies";
		String str1 = "  ";
		String str2 = "  e";
		
		System.out.println(str); // KodNest Technologies
		
		System.out.println(str.toUpperCase()); // KODNEST TECHNOLOGIES
		
		System.out.println(str.toLowerCase()); // kodnest technologies
		
		System.out.println(str.charAt(3)); //N
		
		System.out.println(str.contains("Nest")); // true
		
		System.out.println(str.endsWith("ies")); // true
		System.out.println(str.endsWith("Kod")); // false
		
		System.out.println(str.startsWith("Kod")); // true
		System.out.println(str.startsWith("ies")); // false
		
		System.out.println(str.indexOf('K')); //0
		System.out.println(str.indexOf('e')); //4
		
		System.out.println(str.lastIndexOf('e')); // 18
		
		System.out.println(str1.isBlank()); // true
		System.out.println(str2.isBlank()); // false
		
		System.out.println(str.isEmpty()); // false
		
		System.out.println(str.length());  //20
		
		System.out.println(str.replace("e", "Z")); // KodNZst TZchnologiZs
		
		System.out.println(str.substring(0 )); //KodNest Technologies
		System.out.println(str.substring(0, 4)); //KodN
		
		System.out.println(str2);  //      e
		System.out.println(str2.trim());  //e  ||

	}

}
