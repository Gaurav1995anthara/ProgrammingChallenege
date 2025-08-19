package reBirth;

public class Reverse_a_complete_String_by_traversing_half {

	public static String rev(String a) {
		
		char c[] = a.toCharArray();
		char temp;
		for(int i=0; i<c.length/2; i++) {
			
			temp = c[i];
			c[i] = c[c.length-i-1];
			c[c.length-i-1] = temp;
		}
		
		return String.valueOf(c);
	}
	
	//************************************************************************//
	
	public static String revAndRemoveSpaces(String a) {
		
		a = a.replaceAll("\\s+", " ").trim();
		
		char c[] = a.toCharArray();
		char temp;
		for(int i=0; i<c.length/2; i++) {
			
			temp = c[i];
			c[i] = c[c.length-i-1];
			c[c.length-i-1] = temp;
		}
		
		return String.valueOf(c);
		
	}
	
	public static void main(String[] args) {
		
		String a = "   gaurav   varma   a ";
		String ans = rev(a);
		System.out.println(ans);   //  a   amrav   varuag   
		
		
		// remove all the extra spaces, just should have one space in between the words
		
		String ans1  = revAndRemoveSpaces(a);
		System.out.println(ans1);
		

	}

}
