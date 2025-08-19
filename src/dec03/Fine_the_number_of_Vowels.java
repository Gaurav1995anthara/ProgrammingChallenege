package dec03;

import java.util.regex.Pattern;

public class Fine_the_number_of_Vowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "GauRAv";
		char c[] = a.toCharArray();
		String regex = "[AEIOUaeiou]";
		int vowels = 0;
		for(int i=0;i<c.length;i++) {
			
			if(Pattern.matches(regex, String.valueOf(c[i]))) {
				vowels++;
			}
		}
		
		System.out.println(vowels);
	}

}
