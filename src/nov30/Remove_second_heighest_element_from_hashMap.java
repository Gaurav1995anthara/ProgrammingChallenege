package nov30;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Remove_second_heighest_element_from_hashMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashMap<Character,Integer> hm = new HashMap<Character,Integer>();
		hm.put('A', 10);
		hm.put('B', 5);
		hm.put('C', 30);
		hm.put('D', 50);
		hm.put('E', 20);
		
		ArrayList<Integer> ar = new ArrayList<Integer>(hm.values());
		Collections.sort(ar, Collections.reverseOrder());
		
		int secondheighest = ar.get(1);
		char mykey = 0;
		for(Map.Entry<Character, Integer> entry : hm.entrySet()) {
			
			if(entry.getValue() == secondheighest) {
				
				mykey = entry.getKey();
			}
		}
		
		hm.remove(mykey);
		
		System.out.println(hm);
	}

}
