package dec02;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class LL_String_compression {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "aaabbcc";
		char c[] = a.toCharArray();
		//a3b2c2
		
		LinkedHashMap<Character,Integer> lhm = new LinkedHashMap<Character,Integer>();
		
		for(Character i : c) {
			
			if(!lhm.containsKey(i)) {
				lhm.put(i, 1);
				
			}else {
				lhm.put(i, lhm.get(i)+1);
			}
		}
		
		StringBuffer buff1 = new StringBuffer();
		for(Map.Entry<Character, Integer> entry : lhm.entrySet()) {
			
			buff1.append(entry.getKey()).append(entry.getValue());
		}
		
		System.out.println(buff1.toString());
		
		
		//============================================
		
		String anss = a.chars().mapToObj(c1 -> String.valueOf((char) c1))
		.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet().stream()
		.map(entry -> entry.getKey() + String.valueOf(entry.getValue()))
		.collect(Collectors.joining());
		
		System.out.println(anss);
	}
	

}
