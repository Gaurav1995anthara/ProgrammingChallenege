package z_asked_questions_in_interview;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Stack;

public class NextGreaterElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int arr[] = {4, 2, 5, 6, 2, 25, 17};
	   
		 Stack<Integer> stack = new Stack<Integer>();
		 LinkedHashMap<Integer,Integer> hm = new LinkedHashMap<Integer,Integer>();
		 
		 for(int i : arr) {
			 
			 while(!stack.isEmpty() && stack.peek() < i) {
				 hm.put(stack.pop(), i);
			 }
			 
			 stack.push(i);
		 }
	        
	     while(!stack.isEmpty()) {
	    	 hm.put(stack.pop(), -1);
	     }
	     
	     for(Map.Entry<Integer, Integer> entry : hm.entrySet()) {
	    	 System.out.println(entry.getKey() + "-->" + entry.getValue());
	     }
	}

}
