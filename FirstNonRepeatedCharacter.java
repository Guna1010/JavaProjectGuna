package program.learn.com;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class FirstNonRepeatedCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str= "gunaa";
		char [] charArray= str.toLowerCase().toCharArray();
		LinkedHashMap<Character, Integer> hm =new LinkedHashMap<Character, Integer>();	
		for (char c : charArray) {
					//if (hm.containsKey(c)) {
			hm.put(c, hm.getOrDefault(c, 0)+1 );				
				//}	
		}
		for (char  ch :hm.keySet()) {

			if(hm.get(ch)==1) {//hm.get(ch)>1        first repeated character
				System.out.println("First non repeating character is ="+ ch);
				return;
			}
		}
		System.out.println("No non repeated character found");
	}

}
