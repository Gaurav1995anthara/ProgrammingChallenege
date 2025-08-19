package dec02;

public class String_fetch_numbers_and_add {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "ga6ur39van1vit0h9";
		int sum = 0;
		char[] c = a.toCharArray();
		
		for(int i=0;i<c.length;i++) {
			
			if(Character.isDigit(c[i])) {
				sum = sum + Integer.parseInt(String.valueOf(c[i]));
			}
		}
		
		System.out.println(sum);
	}

}
