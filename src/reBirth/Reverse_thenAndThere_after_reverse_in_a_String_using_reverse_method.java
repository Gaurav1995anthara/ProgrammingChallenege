package reBirth;

public class Reverse_thenAndThere_after_reverse_in_a_String_using_reverse_method {

	public static String rev(String a) {
		
		String b[] = a.split("\\s+");
		
		StringBuffer sb = new StringBuffer();
		
		for(int i=b.length-1;i>=0;i--) {
			
			sb.append(new StringBuffer(b[i]).reverse());
			
			if(i!=0) {
				sb.append(" ");
			}
		}
		
		return sb.toString();
	}
	public static void main(String[] args) {
		
		String a = "gaurav varma is running";     // gninnur si amrav varuag
		
		String ans = rev(a);
		System.out.println("---"+ans+"---");
	}

}
