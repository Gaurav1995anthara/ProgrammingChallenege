package nov28;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Find_the_largest_number_that_does_not_have_duplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {4,10,3,2,7,9,3,4,9,8,10};
		
		LinkedHashMap<Integer,Integer> hm = new LinkedHashMap<Integer,Integer>();
		
		for(Integer i : a) {
			
			if(!hm.containsKey(i)) {
				hm.put(i, 1);
			}else {
				hm.put(i, hm.get(i)+1);
			}
		}
		
		int max = 0;
		
		for(Map.Entry<Integer,Integer>  entry : hm.entrySet()) {
			
			if(entry.getValue() == 1) {	
				
				if(entry.getKey() > max) {
					max = entry.getKey();
				}
				
			}
		}
		
		System.out.println(max);
		
		
		//================================
		
		int ans = Arrays.stream(a).boxed()
		.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
		.entrySet().stream()
		.filter(e -> e.getValue() == 1)
		.map(e -> e.getKey())
		.max(Integer::compare).get();
		// .max((x, y) -> Integer.compare(x, y))
		
		System.out.println(ans);
	}

}
