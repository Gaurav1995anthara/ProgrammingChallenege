package prak;
class PKS{
	
	public PKS add() {
		System.out.println("hello");
		return this;
	}
	
	public PKS aub() {
		System.out.println("sub");
		return this;
	}
	
	public PKS aub1() {
		System.out.println("sub1");
		return this;
	}
	
	public PKS aub2() {
		System.out.println("sub2");
		return this;
	}
}
public class DKS extends PKS{
	
	DKS(){
		add();
		aub();
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		PKS p = new DKS();
		p.aub1().aub2();
		
	}

}
