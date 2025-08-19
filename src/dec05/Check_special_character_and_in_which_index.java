package dec05;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Check_special_character_and_in_which_index {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//check whether it contains special character and in which index
		String a = "gaur&av var*ma!";
		String reg = "[^a-zA-Z0-9]"; 
		char[] c = a.toCharArray();
		
		for(Character i : c) {
			
			if(Pattern.matches(reg, String.valueOf(i)) && !String.valueOf(i).equals(" ")) {
				System.out.println(i);
			}
		}
		
		
		//===================================================================
		//  to find the index
		
		for(int j=0;j<c.length;j++) {
			

			if(Pattern.matches(reg, String.valueOf(c[j])) && !String.valueOf(c[j]).equals(" ")) {
				System.out.println(j);
			}
		}
		
		//=======================================================================
		
		Pattern pt = Pattern.compile("[@$%^&*!]");
		Matcher match = pt.matcher(a);
		
		while(match.find()) {
			System.out.println(match.start());
		}
		
	}

}
