package reBirth;

public class Reverse_a_word_by_removing_extra_space {

	public static String rev(String a) {
		
		a = a.replaceAll("\\s+", " ").trim();
		String b[] = a.split("\\s+");
		
		StringBuffer sb = new StringBuffer();
		
		for(int i=b.length-1; i>=0; i--) {
			
			sb.append(b[i]);
			
			if(i!=0) {
				sb.append(" ");
			}
		}
		
		return sb.toString();
		
	}
	public static void main(String[] args) {
		
		String a = "        the     sky is   blue  .   ";
		String ans = rev(a);
		System.out.println("----"+ans+"----");

	}

}
