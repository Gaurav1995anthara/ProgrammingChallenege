package nov26;

public class Reverse_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav is running";
		String[] s = a.split("\\s+");
		
		StringBuffer sb = new StringBuffer();
		for(int i=s.length-1;i>=0;i--) {
			 sb.append(s[i] + " ");
		}
		
		System.out.println(sb.toString().trim());
		
		//================================================
		// type 2
		
		String ans = "";
		for(int j=s.length-1;j>=0;j--) {
			ans = ans + s[j];
			if(j != 0) {
				ans = ans + " ";
			}
		}
		
		System.out.println(ans);
	}

}
