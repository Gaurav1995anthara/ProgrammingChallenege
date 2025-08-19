package prak;

public class Intra implements IntA, IntA1 {

	@Override
	public void add() {
		System.out.println("add");
	}

	@Override
	public void mul() {
		// TODO Auto-generated method stub
		IntA1.super.mul();
	}

	public static void sub() {

		System.out.println("sub-Intraa");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Intra a = new Intra();
		a.add();
		a.mul();
		
		IntA.sub();

	}

}
