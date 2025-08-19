package z_asked_questions_in_interview;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class Find_all_pairs_with_given_sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {-4,2,1,-1,-3,0,2,-2};
		int sum = -2;
		// sum = -2
		
		LinkedHashSet<Integer> hs = new LinkedHashSet<Integer>();
		HashSet<String> hs1 = new HashSet<String>();
		
		for(int i : a) {
			int ans = sum - i;
			if(hs.contains(ans)) {
				String pair = "(" + ans + "," + i + ")";
				if(!hs1.contains(pair)) {
					System.out.println(pair);
					hs1.add(pair);
				}
			}
			
			hs.add(i);
		}
		
	}

}
