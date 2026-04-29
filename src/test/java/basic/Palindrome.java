package basic;

public class Palindrome {

	public static void main(String[] args) {
		
		String s="MAMA";
		String rev="";
		
		for(int i=s.length()-1;i>=0;i--) {
			rev=rev+s.charAt(i);
			
		}
		if (rev.equals(s)) {
			System.out.println("Palindrome");
		}
		else
		{
			System.out.println("Not palindrome");
		}

	}
	
	/*String s1 = "MADAM";
	String rev = new StringBuilder(s1).reverse().toString();

	if (s1.equals(rev)) {
	    System.out.println("Palindrome");
	} else {
	    System.out.println("Not Palindrome");
	}*/

}
