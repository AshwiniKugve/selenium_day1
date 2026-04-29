package basic;

import java.util.HashMap;

public class UniqueCharacters {

	public static void main(String[] args) {
		
		String s="iamanautomationtester";
		
		HashMap<Character, Integer> map = new HashMap<>();
		for(char c: s.toCharArray()) {
			map.put(c, map.getOrDefault(c, 0)+1);
		}
		
		System.out.println("Unique Characters: ");
		for(char c: s.toCharArray()) {
			if(map.get(c)==1) {
				System.out.println(c);
				map.put(c, 0);
			}
		}
		
	}
}
