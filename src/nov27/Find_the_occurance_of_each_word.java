package nov27;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Find_the_occurance_of_each_word {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav is running and gaurav is also sleeping and gaurav is running with bat";
		String s[] = a.split("\\s+");
		
		LinkedHashMap<String,Integer> hm = new LinkedHashMap<String,Integer>();
		
		for(String i : s) {
			
			if(!hm.containsKey(i)) {
				hm.put(i, 1);
			}else {
				hm.put(i, hm.get(i)+1);
			}
		}
		
		
		for(Map.Entry<String, Integer> entry : hm.entrySet()) {
			
			System.out.println(entry.getKey() + "--" + entry.getValue());
		}
		
		System.out.println("=====================================================================");
		
		// java 8
		//================================================================
		
		Arrays.stream(a.split("\\s+")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet()
		.forEach((i) -> System.out.println(i.getKey() + "--" + i.getValue()));
	}

}
