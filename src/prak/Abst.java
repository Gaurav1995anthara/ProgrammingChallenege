package prak;

abstract class Fath {

	public abstract void add();

	public void sub() {
		System.out.println("sub");
	}

	public Fath(){
		System.out.println("constructor");
	}
	
	public static void mul() {
		System.out.println("mul");
	}

	public final void div() {
		System.out.println("div");
	}
	
	
}

public  class Abst extends Fath{
	
	public  void add() {
		System.out.println("add");
	}
	
	public void sub() {
		System.out.println("sub-c");
	}

	public static void mul() {
		System.out.println("mul-c");
	}

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Fath f = new Abst();
		f.add();
		f.sub();
		f.mul();
		f.div();
		
	}

}
