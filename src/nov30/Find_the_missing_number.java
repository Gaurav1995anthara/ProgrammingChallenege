package nov30;

public class Find_the_missing_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {5,6,8,9,10,11};
		//int n = a.length+1;
		
		int min = a[0];
		int max = a[a.length-1];
		
		int fulltotal = 0;
		
		for(int i=min;i<=max;i++) {
			fulltotal = fulltotal + i;
		}
		
		int misstotal =0;
		
		for(int i=0;i<a.length;i++) {
			misstotal = misstotal + a[i];
		}
	
		int misingnum = fulltotal - misstotal;
		System.out.println(misingnum);
	}

}
