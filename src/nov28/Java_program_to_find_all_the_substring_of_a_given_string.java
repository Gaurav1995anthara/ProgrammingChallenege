package nov28;

import java.util.stream.IntStream;

public class Java_program_to_find_all_the_substring_of_a_given_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "abcd";
		
		for(int i=0; i< a.length();i++) {
			
			for(int j=i+1; j<= a.length(); j++) {
				
				System.out.println(a.substring(i,j));
			}
		}
		
		System.out.println("============================================");
		
		String input = "abcd";
		
		 IntStream.range(0, input.length())
         .forEach(i -> 
                 IntStream.range(i + 1, input.length() + 1)
                         .mapToObj(j -> input.substring(i, j))
                         .forEach(System.out::println)
         );
	}

}

