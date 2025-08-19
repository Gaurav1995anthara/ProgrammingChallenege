package z_asked_questions_in_interview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Common_elements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> list1 = new ArrayList<>(Arrays.asList("apple", "banana", "cherry"));
		List<String> list2 = Arrays.asList("banana", "date");

		list1.retainAll(list2);  // list1 will now only contain common elements
		System.out.println(list1);  // Output: [banana]
	}

}
