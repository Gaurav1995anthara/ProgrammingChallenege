package z_asked_questions_in_interview;

import java.util.Arrays;

public class Square_of_even_num {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {1,4,3,6,8};
		int b[] = new int[a.length];
		

		for(int i=0;i<a.length;i++) {
			
			if(a[i]%2 == 0) {
				
				b[i] = a[i] * a[i];
			}else{
				b[i] = a[i];
			}
		}
		
		System.out.println(Arrays.toString(b));
		
		//-=======================
		
		int c[] = Arrays.stream(a).boxed().mapToInt(i -> i % 2 == 0 ? (i*i) : i).toArray();
		System.out.println(Arrays.toString(c));
	}

}
