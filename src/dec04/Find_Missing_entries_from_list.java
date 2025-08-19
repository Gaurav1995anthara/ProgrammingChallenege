package dec04;

import java.util.Arrays;
import java.util.List;

public class Find_Missing_entries_from_list {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> arr1 = Arrays.asList("one plus","samsung","apple","vivo","oppo");
		
		List<String> arr2 = Arrays.asList("one plus","apple");
		
		for(String i : arr1) {
			if(!arr2.contains(i)) {
				System.out.println(i);
			}
		}
	}

}
