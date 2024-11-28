package nov26;

public class Reverse_each_word_at_the_same_position {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav is running";
		String[] s = a.split("\\s+"); 
		
		StringBuffer sb = new StringBuffer();
		
		for(String i : s) {
			
			StringBuffer sd = new StringBuffer(i);
			
			 sb.append(sd.reverse()).append(" ");
		}
		
		System.out.println(sb.toString().trim());
		
		
		//======================================
		
		String ans = "";
		for(int j=0;j<s.length;j++) {
			
			char c[] = s[j].toCharArray();
			
			for(int k=c.length-1;k>=0;k--) {
				
				ans = ans.concat(String.valueOf(c[k]));
			}
			
			ans = ans.concat(" ");
		}
		
		System.out.println(ans.trim());
		
		//=============================================
		
		StringBuffer dp = new StringBuffer();
		
		for(int m=0;m<s.length;m++) {
			
			dp.append(new StringBuffer(String.valueOf(s[m])).reverse()).append(" ");
		}
		
		System.out.println(dp.toString().trim());
	}

}
