package program.learn.com;

import java.util.HashMap;
import java.util.Map.Entry;

public class RepeatedWordsInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str= "Gunasekar is my friend is my";
		String [] strArray=str.toLowerCase().split("\\s");
		
		HashMap<String, Integer> hm = new HashMap<String, Integer>();
		for (String st : strArray) {
	if (hm.containsKey(st)) {
		hm.put(st, hm.get(st)+1);
			
	}		
	else {
		hm.put(st, 1);
	}	
		
		}
		System.out.println("Each word count: "+hm);
		
		//Repeated words in string
		for(Entry<String, Integer> entry :hm.entrySet()) {
			if(entry.getValue()>1) {
				System.out.println(entry.getKey()+ "=" + entry.getValue());
			}
		

	}

	}

}
