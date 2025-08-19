package reBirth;

public class Reverse_a_String_with_preserving_space {

	public static String rev(String a) {

		char c[] = a.toCharArray();
		StringBuffer sb = new StringBuffer();
		/*
		 * int i=0; for(int j=c.length-1; j>=0; j--) {
		 * 
		 * if(c[i] != ' ') {
		 * 
		 * sb.append(c[j]);
		 * 
		 * }else {
		 * 
		 * sb.append(' '); }
		 * 
		 * i++; }
		 * 
		 * return sb.toString();
		 */
		int j = c.length - 1;
		int i = 0;
		while (j >= 0) {

			if (c[i] != ' ') {

				sb.append(c[j]);
				i++;
				j--;
			}else {
				sb.append(' ');
				i++;
				j--;
			}
		}
		
		return sb.toString();
	}

	
	public static String rev1(String a) {
		
		char c[] = a.toCharArray();
		char d[] = new char[c.length];
		
		
		for(int i=0; i<c.length; i++) {
			
			if(c[i] == ' ') {
				d[i] = ' ';
			}
		}
		
		
		int j = d.length-1;
		for(int i=0; i<c.length; i++) {
			
			if(c[i]!= ' ') {
				
				if(d[j] == ' ') {
					
					j--;
				}
					 d[j] = c[i];
					 j--;
				
			}
		}
		
		return String.valueOf(d);
	}
	public static void main(String[] args) {

		String a = "gaur is running";
		// gnin nu rsiruag

	//	String ans = rev(a);
	//	System.out.println("--"+ans+"---");

		
		String res = rev1(a);
		System.out.println(res);
	}

}
