package dec01;

import java.util.Arrays;

public class Remove_white_space_in_a_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gau#%rav*    i!s a         ru&@nning";
		a = a.replaceAll("[^a-zA-Z0-9]", "").replaceAll("\\s+", " ");
		
		System.out.println(a);
		
	}

}
