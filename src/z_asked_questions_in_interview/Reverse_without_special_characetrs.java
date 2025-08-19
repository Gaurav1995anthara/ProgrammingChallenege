package z_asked_questions_in_interview;

import java.util.Arrays;
import java.util.regex.Pattern;

public class Reverse_without_special_characetrs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	/*
		String a = "gau$ra@v";
		char c[] = a.toCharArray();
		char temp;
		int i=0;
		int j=c.length-1;
		
		while(i<j) {
			if(Character.isAlphabetic(c[i]) && Character.isAlphabetic(c[j])) {
				
				temp = c[i];
				c[i] = c[j];
				c[j] = temp;
				i++;
				j--;
				
			}else if(!Character.isAlphabetic(c[i])) {
				i++;
			}else if(!Character.isAlphabetic(c[j])) {
				j--;
			}
		}
		
		System.out.println(String.valueOf(c));
		
		
		*/
		
		
		
		
		String a = "gau$ra@v var!!ma*";
		String b[] = a.split("\\s+");
		String reg = "[a-zA-Z0-9]";
		char temp;
		StringBuffer ans = new StringBuffer();
		
		for(int k=0;k<b.length;k++) {
			
			char c[] = b[k].toCharArray();
			
			int i = 0;
			int j = c.length-1;
			
			while(i<j) {
				if(Character.isAlphabetic(c[i]) && Character.isAlphabetic(c[j])) {
					
					temp = c[i];
					c[i] = c[j];
					c[j] = temp;
					i++;
					j--;
					
				}else if(!Character.isAlphabetic(c[i])) {
					i++;
				}else if(!Character.isAlphabetic(c[j])) {
					j--;
				}
			}
			
			ans.append(String.valueOf(c)).append(" ");
		}
		
		System.out.println(ans.toString().trim());
		
	}

}
