package dec02;

import java.util.Arrays;
import java.util.stream.Collectors;

public class LL_Sort_a_given_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav";
		
		String sorted = a.chars().sorted()
		.mapToObj(c -> String.valueOf((char) c)).collect(Collectors.joining());
		
		System.out.println(sorted);
		
		//-------------------------------------
		
		String result = a.chars().distinct().boxed().sorted((c1, c2) -> c2 - c1)
		.map(c -> String.valueOf((char) c.intValue()))
        .collect(Collectors.joining());
	}

}
