package interview;

public class ReverseSentence {

	public static void main(String[] args) {


		String s="I am working in Deloitte";
		String rev ="";
		
		String[] words= s.split(" ");
		
		for(int i=words.length-1;i>=0;i--) {
			rev=rev+ words[i] + " ";
		}
		
		System.out.println("Original String: " +s);
		System.out.println("Reverse String: " + rev);
				

	}

}
