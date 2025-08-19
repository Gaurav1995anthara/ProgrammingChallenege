package nov29;

import java.util.Arrays;

public class Move_zero_to_first {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a = {7, 0, 1, 0, 3, 12, 0};
		
		int index = a.length-1;
		
		for(int i=a.length-1;i>=0;i--) {
			
			if(a[i]!=0) {
				
				a[index] = a[i];
				index--;
			}
		}
		
		while(index >= 0) {
			a[index] = 0;
			index--;
		}
		
		System.out.println(Arrays.toString(a));
	}

}

// 