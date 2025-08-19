package dec05;

public class String_programs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "ab ui nn bbb cc de oqk";
		StringBuffer sb = new StringBuffer();
		//ab ui n b c d oq
		String b[] = a.split("\\s+");
		
		for(int i=0;i<b.length;i++) {
			
			char c[] = b[i].toCharArray();
			
			char prev = Character.MIN_VALUE;
			
			for(Character j : c) {
				
				if(prev != j) {
					sb.append(j);
				}
				
				prev = j;
			}
			
			
			sb.append(" ");
			
			
		}
		
		System.out.println(sb.toString());
	}

}
