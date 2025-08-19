package dec01;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Remove_duplicates_from_sorted_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int[] nums = {1,1, 2, 2, 3, 4, 4, 5};
		 
		 List<Integer> removedup = Arrays.stream(nums).boxed().distinct().collect(Collectors.toList());
		 
		 Object[] ans =  removedup.toArray();
		 
		 System.out.println(Arrays.toString(ans));
		
		 
		 
	}

}
