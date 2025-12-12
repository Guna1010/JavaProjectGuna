package program.learn.com;

import java.util.HashMap;
import java.util.Map.Entry;


public class CharacterOccurrence {

	public static void main(String[] args) {

		String str="I love India";
		String str1 =str.toLowerCase().replaceAll("\\s", "");

		HashMap<Character, Integer> hm= new HashMap<Character, Integer>();
		for (char c : str1.toCharArray()) {
			if (hm.containsKey(c)) {
				hm.put(c, hm.get(c)+1);
			}
			else {
				hm.put(c, 1);
			}
		}
		System.out.println("Character occurrence is: "+ hm);
		System.out.println("\s");
		for (Entry<Character, Integer> entry : hm.entrySet()) {
			System.out.println("Each occurrence: "+ entry.getKey()+"="+ entry.getValue());
		}
		
		
	}

	
	
}
