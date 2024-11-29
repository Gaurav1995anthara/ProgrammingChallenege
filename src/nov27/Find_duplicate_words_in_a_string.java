package nov27;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Find_duplicate_words_in_a_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav is running and gaurav is also sleeping and gaurav is running with bat";
		String s[] = a.split("\\s+");
		
		// map
		HashMap<String,Integer> hs = new HashMap<String,Integer>();
		
		for(String i : s) {
			
			if(!hs.containsKey(i)) {
				hs.put(i, 1);
			}else {
				hs.put(i, hs.get(i)+1);
			}
		}
		
		for(Map.Entry<String, Integer> entry : hs.entrySet()) {
			
			if(entry.getValue()>1) {
				System.out.println(entry.getKey());
			}
		}
		
		System.out.println("=====================================================");
		
		// using java 8
		
		Arrays.stream(a.split("\\s+")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet().stream()
		.filter((i) -> i.getValue()>1)
		.forEach((i) -> System.out.println(i.getKey()));
		
		
	}

}
