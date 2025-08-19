package nov29;

import java.util.Stack;


public class Paranthesis_checker {

	public static boolean para(String a) {
		
		Stack<Character> c = new Stack<Character>();
				
		for(int i=0;i<a.length();i++) {
			
			char k = a.charAt(i);
			
			if(k == '(' || k == '{' ||k  == '[') {
				c.push(k);
			}else if(c.isEmpty()) {
				return false;
			}else if(!(c.peek()== '(' && k == ')' || c.peek()== '[' && k == ']' || c.peek()== '{' && k == '}' )) {
				return false;
			}else {
				c.pop();
			}
		}
		return c.isEmpty();
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "{(([]))}";
		System.out.println(para(a));		
	}

}
