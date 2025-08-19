package z_asked_questions_in_interview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Find_missing_entries_from_list {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> a = Arrays.asList("onep","sam","app","vivo","oppo");
		List<String> b = Arrays.asList("onep","app","oppo");
		
		for(String s : a) {
			
			if(!b.contains(s)) {
				System.out.println("----"+s);
			}
		}
		
		//----------------------------------------------
		List<String> missing = new ArrayList<String>(a);
				
		missing.removeAll(b);
		
		System.out.println(missing);
		
		//======================================================================
		
		a.stream().filter(k -> !b.contains(k))
		.forEach(i -> System.out.println(i));
		
		
	}

}
