package prak;

public interface IntA {

	public void add();
	
	public static void sub() {
		
		System.out.println("sub");
	}
	
	 default void mul() {
		System.out.println("mul");
	}
	
	private void div() {
		System.out.println("div");
	}
}

interface IntA1 {

	public void add();
	
	public static void sub() {
		
		System.out.println("sub1");
	}
	
	 default void mul() {
		System.out.println("mul1");
	}
	
	private void div() {
		System.out.println("div1");
	}
}


	

