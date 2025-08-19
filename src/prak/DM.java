package prak;
class Bike{
	
	int speed = 90;
	
	public void run() {
		System.out.println(speed);
	}
}
public class DM extends Bike {

	int speed = 180;
	
	public void run() {
		System.out.println(speed);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Bike b = new DM();
		System.out.println(b.speed);
		b.run();
	}

}
