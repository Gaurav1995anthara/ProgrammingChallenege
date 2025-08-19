package z_asked_questions_in_interview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Find_the_largest_number_in_a_list {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {2,4,1,6,4,7,3,9,3};
		
		int ans = Arrays.stream(a).max().getAsInt();
		System.out.println(ans);
		
		ArrayList<Integer> ar = new ArrayList<Integer>();
		
		for(int j : a) {
			ar.add(j);
		}
		
		ar.sort(Collections.reverseOrder());
		System.out.println(ar.get(0));
	}

}
