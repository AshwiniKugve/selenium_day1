package basic;

import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) {
		
		String s1= "MAD";
		String s2= "DAM";
		
		char[] c1=s1.toCharArray();
		char[] c2=s2.toCharArray();
		
		System.out.println(c1);
		System.out.println(c2);
		
		Arrays.sort(c1);
		Arrays.sort(c2);
		
		System.out.println(c1);
		System.out.println(c2);
		
		if(Arrays.equals(c1, c2))
		{
			System.out.println("Anagram");
		}
		else
		{
			System.out.println("Not Anagram");
		}
		

	}

}
