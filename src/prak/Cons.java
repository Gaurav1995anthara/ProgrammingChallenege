package prak;
class PJ{
	
	 PJ(){
		 System.out.println("dddPPP");
	}
	
	PJ(int a, int b){
		System.out.println("dddPPP123");
	}
	public void add() {
		
	}
}
public class  Cons extends PJ {

	Cons(){
		this(3,4);
		System.out.println("ddd");
	}
	
	Cons(int a, int b){
		System.out.println("ddd12");
	}
	public void add() {
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		PJ p = new Cons();
	}

}
