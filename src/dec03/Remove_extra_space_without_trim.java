package dec03;

public class Remove_extra_space_without_trim {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "   gaurav   ";               //gaurav//
		a = a.replaceAll("\\s+", "");
		System.out.println(a);
		
		//================================================= 
		
		
		String b = "    gaurav    is running    ";     //gaurav    is running//
		
		int start = 0;
		
		while(start < b.length() && b.charAt(start) == ' ') {
			start ++;
		}
		
		int end = b.length()-1;
		
		while(end >=0 && b.charAt(end) == ' ') {
			end --;
		}
		
		System.out.println(b.substring(start, end+1));
		
		
		//======================================================
		
		
		String c = "    gaurav    is running    ";       //gaurav is running//
		
		int start1 = 0;
		
		while(start < c.length() && b.charAt(start1) == ' ') {
			start1 ++;
		}
		
		int end1 = c.length()-1;
		
		while(end >=0 && b.charAt(end1) == ' ') {
			end1 --;
		}
		
		System.out.println(c.substring(start1, end1+1).replaceAll("\\s+", " "));
	}

}
