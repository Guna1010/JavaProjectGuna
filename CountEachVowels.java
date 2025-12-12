package program.learn.com;

import java.util.HashMap;
import java.util.Map.Entry;

public class CountEachVowels {

	public static void main (String [] args) {
		String str= "Gunasekar is my friend".replaceAll("\\s", "").toLowerCase();

		HashMap<Character, Integer> hm= new HashMap<Character, Integer>();
		for (char c : str.toCharArray()) {
			
			if ("aeiou".indexOf(c)!=-1) {
				//hm.put(c,  hm.getOrDefault(c, 0)+1);  //this line can replace till 20th line
				if (hm.containsKey(c)) {
				    hm.put(c, hm.get(c)+1 );
				   
				} else {
				    hm.put(c, 1);
				}
			}

		}
		for (Entry<Character, Integer> entry : hm.entrySet()) {
			System.out.println(entry.getKey()+ ": count is="+ entry.getValue() );

			
		}
		
		
	}


}
