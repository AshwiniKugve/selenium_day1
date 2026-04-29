package basic;

import java.util.HashMap;

public class StringDuplicateHashmap {

	public static void main(String[] args) {
		
		String str="programming";
		
		HashMap<Character, Integer> map=new HashMap<>();
		
		for(char c: str.toCharArray()) {
			map.put(c, map.getOrDefault(c, 0)+1);
		}
		
		System.out.println("Duplicate Characters: ");
		for(char c: map.keySet()) {
			if(map.get(c)>1) {
				System.out.println(c +"->" + map.get(c));
				map.put(c, 0);
			}
		}
		
		String s="Iamanautomationtester";
		
		HashMap<Character, Integer> map1 = new HashMap<>();
		
		for(int i=0;i<s.length();i++) {
			char ch =s.charAt(i);
			map1.put(ch, map1.getOrDefault(ch, 0)+1);
			}
		
		System.out.println("Duplicate Characters: ");
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(map1.get(ch)>1) {
				System.out.println(ch + "->" + map1.get(ch));
				map1.put(ch, 0);
			}
		}
		
	}
}

