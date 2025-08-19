package prak;

import java.util.Arrays;

public class Stg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		char c[] = {'a','b','c'};
		String s = new String(c);
		
		String k = new String("gaurav is running");
		String p[] = {"gaurav","varma"};
		
		System.out.println(s);
		System.out.println(k);
		System.out.println(Arrays.toString(p));
		System.out.println(String.valueOf(c));
		System.out.println(Arrays.toString(c));
		
		int l[] = {1,2,3};
		System.out.println(String.valueOf(l));
	}

}
