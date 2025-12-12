package program.learn.com;

import java.util.HashMap;

public class FindMaxCharCountInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str= "uunna";
		char[] charArray= str.toLowerCase().toCharArray();

		HashMap<Character, Integer> hm= new HashMap<Character, Integer>();

		for(   char c:charArray) {

			if(hm.containsKey(c)) {
				hm.put(c, hm.get(c)+1);	
			}

			else {
				hm.put(c,1);
			}
		}
		int max_count=0;
		
		for(int i:  hm.values()) {
			
			if(i>max_count) {
				max_count=i;
			}
		}
		System.out.println("Max count in strig="+max_count);
		//char max_char=' ';
		//max_char=ch;
		
	
		for(char ch: hm.keySet()) {
			
			if(hm.get(ch)==max_count) {
				System.out.println("Max count characters are: "+ ch);
			}
		}
		
	}
}