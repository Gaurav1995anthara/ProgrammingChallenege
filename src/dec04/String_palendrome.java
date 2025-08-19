package dec04;

public class String_palendrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "nipin";
		char c[] = a.toCharArray();
		int j = a.length()-1;
		boolean flag = true;
		for(int i=0;i<c.length/2;i++) {
			
			if(c[i] != c[j]) {
				flag = false;
			}else {
				j--;
			}
		}
		
		if(flag == true) {
			System.out.println("Palendrome");
		}else {
			System.out.println("Not palendrome");
		}
	}

}
