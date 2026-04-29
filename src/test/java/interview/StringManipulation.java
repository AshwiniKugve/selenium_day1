package interview;

import java.util.HashMap;

public class StringManipulation {

	public static void main(String[] args) {
		
		String input ="aabbcddab";
		
		StringBuffer output = new StringBuffer();
		
		HashMap<Character, Integer> map=new HashMap<>();
		for(char c: input.toCharArray())
		{
			map.put(c, map.getOrDefault(c, 0)+1);
		}
		
		for(char key: map.keySet()) {
			output.append(key);
			output.append(map.get(key));
		}
		System.out.println(output);

	}

}
