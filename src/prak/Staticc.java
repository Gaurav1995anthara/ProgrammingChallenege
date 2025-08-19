package prak;

public class Staticc {

	static int a;
	int b;
	static int c = 10;
	int d = 20;
	
	
	static {
		
		static int y;
		int z;
		a = 100;
		b = 200;
		c = 300;
		d = 400;
		
		int k = 300;   // local
	}
	
	{
		a = 100;
		b = 200;
		c = 300;
		d = 400;
		
	}
	
	Staticc(){
		
		a = 100;
		b = 200;
		c = 300;
		d = 400;
	}
	
	public void add() {
		
		
		a = 100;
		b = 200;
		c = 300;
		d = 400;
	}
	
	public static void sub() {
		
		
		a = 100;
		b = 200;
		c = 300;
		d = 400;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Staticc c = new Staticc();
		c.sub();
	}

}
