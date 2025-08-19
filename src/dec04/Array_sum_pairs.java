package dec04;

import java.util.HashSet;

public class Array_sum_pairs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int p[] = {-4,2,1,-1,-3,0,2,-2};
		
		// find pairs who's sum is equal to -2
		//8
		/*
		for(int i=0;i<p.length-1;i++) {
			
			for(int j=i+1;j<=p.length-1;j++) {
				
				if(p[i] + p[j] == -2) {
					
					System.out.println(p[i] + " , " + p[j]);
				}
			}
		}
		*/
		
		 int target = -2;

		 HashSet<String> seenPairs = new HashSet<>();
	        HashSet<Integer> set = new HashSet<>();

	        System.out.println("Pairs with sum equal to " + target + ":");
	        for (int num : p) {
	            int complement = target - num;
	            if (set.contains(complement)) {
	                String pair = "(" + complement + ", " + num + ")";
	                if (!seenPairs.contains(pair)) {
	                    System.out.println(pair);
	                    seenPairs.add(pair);
	                }
	            }
	            set.add(num);
	        }
	}

}
