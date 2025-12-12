package program.learn.com;

import java.util.HashMap;
import java.util.Map.Entry;


public class DuplicateCharacterString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str= "Gunasekar";
		String  str2= str.toLowerCase();
		HashMap<Character, Integer> hm= new HashMap<Character, Integer>();

		for (char c : str2.toCharArray()) {

			if (hm.containsKey(c)) {
				hm.put(c, hm.get(c)+1);
			}
			else {
				hm.put(c, 1);
			}
		}
		System.out.println("Each character count is: "+hm);
		for (Entry<Character, Integer>  entry:  hm.entrySet()) {
			if (entry.getValue()>1) {
            System.out.println("Dupliacter characters are: "+ entry.getKey()+ "="+ entry.getValue());
			}
		}

	}

}
