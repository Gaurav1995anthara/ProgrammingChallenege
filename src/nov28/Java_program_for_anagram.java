package nov28;

import java.util.Arrays;

public class Java_program_for_anagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "nikil";
		String b = "lnkii";
		boolean flag = true;
		
		if(a.length()!=b.length()) {
			flag = false;
		}else {
			
			char c[] = a.toCharArray();
			char d[] = b.toCharArray();
			
			Arrays.sort(c);
			Arrays.sort(d);
				
			if(String.valueOf(c).equalsIgnoreCase(String.valueOf(d))) {
				flag = true;
			}else {
				flag = false;
			}
		}
		
		if(flag == true) {
			System.out.println("Anagram");
		}else {
			System.out.println("not anagram");
		}
	}

}
