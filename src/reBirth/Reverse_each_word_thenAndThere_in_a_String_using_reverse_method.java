package reBirth;

public class Reverse_each_word_thenAndThere_in_a_String_using_reverse_method {

	public static String rev(String a) {
		
		String b[] = a.split("\\s+");
		
		StringBuffer sb1 = new StringBuffer();
		
		for(int i=0; i<b.length; i++) {
			
			sb1.append(new StringBuffer(b[i]).reverse());
			
			if(i!=b.length-1) {
				sb1.append(" ");
			}
		}
		
		return sb1.toString();
	}
	public static void main(String[] args) {
		
		String a = "gaurav varma is running";
		String ans = rev(a);
		System.out.println("---"+ans+"---");
	}

}
