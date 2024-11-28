package nov26;

public class Reverse_complete_string_again_reverse_words {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav is running";
		String[] s = a.split("\\s+");
		
		StringBuffer sb = new StringBuffer();
		
		for(int i=s.length-1;i>=0;i--) {
			
			StringBuffer sk = new StringBuffer(s[i]);
			
			sb.append(sk.reverse()).append(" ");
			
		}
		
		System.out.println(sb.toString().trim());
	}

}
