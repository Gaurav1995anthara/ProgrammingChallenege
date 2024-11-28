package nov26;

public class Reverse_complete_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav varma";
		char c[] = a.toCharArray();
		
		// type 1
			
		String rev = "";
		
		for(int i=c.length-1;i>=0;i--) {
			
			rev = rev + c[i];
		}
		
		System.out.println(rev);
		
		
		//==============================================
		
		// type 2
		
		char tmp;
		for(int j=0;j<c.length/2;j++) {
			
			tmp = c[j];
			c[j] = c[c.length-j-1];
			c[c.length-j-1] = tmp;
		}
		
		System.out.println(String.valueOf(c));
		
		//==============================================
		
		// type 3
		
		StringBuffer sb = new StringBuffer(a);
		
		System.out.println(sb.reverse());
		
	}

}
