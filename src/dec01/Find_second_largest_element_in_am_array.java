package dec01;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Find_second_largest_element_in_am_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Integer a[] = {45, 51, 28, 75, 49,52, 42};
		
		List<Integer> arr = new ArrayList<>(Arrays.asList(a));
		Collections.sort(arr, Collections.reverseOrder());
		System.out.println(arr.get(1));
		
		//--------------------------------------------------------
		
		int largest = 0;
		int secondlargest = 0;
		
		for(int i=0;i<a.length;i++) {
			
			if(a[i]>largest) {
				secondlargest = largest;
				largest = a[i];
								
			}else if(a[i] < largest && a[i]> secondlargest) {
				secondlargest = a[i];
			}
		}
		
		System.out.println(secondlargest);
	}

}
