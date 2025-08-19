package prak;

public class Immu {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String c1 = "gaurav";
		String c2 = "gaurav";
		String c3 = "gaurav";
		
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
		
		System.out.println("================");
		c3.concat("varma");
		
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
		
		System.out.println("================");
		c3 = c3.concat("varma");
		
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
	}

}
