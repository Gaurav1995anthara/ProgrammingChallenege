package reBirth;

public class Reverse_each_word_thenAndThere_in_a_String_without_reverse_method {

	public static String rev(String a) {
		
		String b[] = a.split("\\s+");
		
		StringBuffer sb = new StringBuffer();
		
		for(int i=0; i<b.length; i++) {
			
			char c[] = b[i].toCharArray();
			
			for(int j=c.length-1; j>=0; j--) {
				
				sb.append(c[j]);
			}
			
			if(i!=b.length-1) {
				sb.append(" ");
			}
		}
		
		return sb.toString();
	}
	public static void main(String[] args) {
		
		String a = "gaurav varma is running";
		//varuag amrav si gninnur
		
		String ans = rev(a);
		System.out.println("--"+ans+"--");

	}

}
