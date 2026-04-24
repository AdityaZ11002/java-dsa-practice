
package String_Bulider_Buffer;

public class Main1 {

	public static void main(String[] args) {
		
		 StringBuilder sb = new StringBuilder();
//		 StringBuffer sb = new StringBuffer();  // for both object output is same.
		 
		 System.out.println(sb.capacity());
		 System.out.println(sb.length());
		 
		 sb.append("Java");  // 'append' used to insert a more text
		 
		 System.out.println(sb.capacity());
		 System.out.println(sb.length());
		 
		 sb.append(" is a Programming Language");
		 
		 System.out.println(sb.capacity());  
		 System.out.println(sb.length());
		 

	}

}
