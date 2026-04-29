package basic;

import java.util.LinkedHashSet;

public class LinkedHashSetUnique {

	public static void main(String[] args) {
		
		String s="programming";
		
		LinkedHashSet<Character> set = new LinkedHashSet<>();
		
		for(char c: s.toCharArray()) {
			set.add(c);
		}
		
		StringBuilder result= new StringBuilder();
		for(char c: set) {
			result.append(c);
			
		}
		
		System.out.println(result.toString());
		

	}

}
