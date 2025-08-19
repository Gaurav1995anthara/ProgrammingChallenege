package prak;

public class ImmuNew {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = new String("gaurav");
		String b = new String("gaurav");
		String c = new String("gaurav");
		
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println("===================");
		c.concat("varma");
		
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println("===================");
		c = c.concat("varma");
		
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
	}

}
