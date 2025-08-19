package reBirth;

public class Reverse_a_complete_String_using_StringBuffer {

	public static String rev(String a) {
		
		char c[] = a.toCharArray();
		StringBuffer sb = new StringBuffer();
		
		for(int i=c.length-1; i>=0; i--) {
			
			sb.append(c[i]);
		}
		
		return sb.toString();
	}
	public static void main(String[] args) {
		
		String a = "gaurav varma a";
		String ans = rev(a);
		System.out.println(ans);

	}

}
