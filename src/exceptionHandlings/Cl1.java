package exceptionHandlings;

public class Cl1 {

	public static void add() {
		System.out.println("add");
	}
	
	public static void sub() throws ArithmeticException{
		System.out.println("sub");
	}
	
	public static void div() throws InterruptedException {
		Thread.sleep(1000);
		System.out.println("div");
	}
}
