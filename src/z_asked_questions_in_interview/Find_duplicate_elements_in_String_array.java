package z_asked_questions_in_interview;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Find_duplicate_elements_in_String_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav varma is running and also gaurav is sleeping and gaurav varma the best";
		String arr[] = a.split("\\s+");
		
		HashMap<String,Integer> hs = new HashMap<String,Integer>();
		
		for(String i : arr) {
			
			if(!hs.containsKey(i)) {
				hs.put(i, 1);
			}else {
				hs.put(i, hs.get(i)+1);
			}
		}
		
		for(Map.Entry<String, Integer>  entry : hs.entrySet()) {
			
			if(entry.getValue()>1) {
				System.out.println(entry.getKey() + "---" + entry.getValue());
			}
		}
		
		
		//=====================================================
		
		
	
		System.out.println("================= find duplicates using streams ===========================");
		System.out.println();
		Arrays.stream(a.split("\\s+"))
		.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet().stream()
		.filter(i -> i.getValue()>1)
		.map((i -> i.getKey() + "----" +  i.getValue()))
		.forEach(i -> System.out.println(i));
	
		

		System.out.println("================= remove duplicates using streams ===========================");
		System.out.println();
		
		List<String> ans = Arrays.stream(a.split("\\s+"))
		.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet().stream()
		.filter(i -> i.getValue() == 1)
		.map(i -> i.getKey())
		.collect(Collectors.toList());
		System.out.println(ans);
		
		
		
		
	}

}
