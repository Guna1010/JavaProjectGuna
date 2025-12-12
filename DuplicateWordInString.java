package program.learn.com;

import java.util.HashMap;

public class DuplicateWordInString {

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
		
		
		

	}

}
