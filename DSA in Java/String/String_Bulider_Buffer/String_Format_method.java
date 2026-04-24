package String_Bulider_Buffer;

public class String_Format_method {

	public static void main(String[] args) {


		double a = 1234.56789;
		
		String res = String.format("%.2f", a);
		String rest = String.format("Price:%.0f", a);
		
		System.out.println(res);
		System.out.println(rest);

	}

}
