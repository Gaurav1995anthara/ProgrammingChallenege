package z_asked_questions_in_interview;

import java.util.Arrays;

public class Rotate_n_times {

	public static void reverse(int[] a, int start, int end) {
		int temp;
		while(start<end) {
			temp = a[start];
			a[start] = a[end];
			a[end] = temp;
			start++;
			end--;
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {1,2,3,4,5,6,7};
	
		int n = 3;
		// output : 5,6,7,1,2,3,4
		
		// 7,6,5,4,3,2,1
		// 5,6,7
		//      1,2,3,4
		
		reverse(a,0,a.length-1);
		reverse(a,0,n-1);
		reverse(a,n,a.length-1);
		
		System.out.println(Arrays.toString(a));
	}

}
