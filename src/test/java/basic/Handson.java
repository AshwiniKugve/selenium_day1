package basic;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;

public class Handson {

	public static void main(String[] args) {
		
	String s="swiss";
	
	LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();

	for(char c: s.toCharArray()) {
		map.put(c, map.getOrDefault(c, 0)+1);
	}
	for(char c: map.keySet()) {
		
	}
	
	}
}
