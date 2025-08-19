package prak;

public class Stringhff {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	   //Showing 1 to 10 of 17481 (1749 Pages)
		String pages = "Showing 1 to 10 of 17481 (1749 Pages)";
		int start = pages.indexOf("(");
		int end = pages.indexOf("Pages");
		
		System.out.println(start);
		System.out.println(end);
		
		String totalPages = pages.substring(start+1, end-1);
		System.out.println(totalPages);
		
		
		int totalpage = Integer.parseInt(totalPages);
		
		System.out.println(totalpage);
		
	}

}
