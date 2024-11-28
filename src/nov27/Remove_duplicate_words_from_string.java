package nov27;

import java.util.Arrays;

public class Remove_duplicate_words_from_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav is running and gaurav is also sleeping and gaurav is running with bat";
		String s[] = a.split("\\s+");
		String ans = "";
		
		for(int i=0;i<s.length;i++) {
			
			if(!ans.contains(s[i])) {
				ans = ans + s[i] + " ";
			}
		}
		
		System.out.println(ans);
		
		System.out.println("===================================================");
		
		// java 8
		
		Arrays.stream(a.split("\\s+")).distinct().forEach((i) -> System.out.println(i));
	}

}
