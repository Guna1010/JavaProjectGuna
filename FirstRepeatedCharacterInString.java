package program.learn.com;


import java.util.LinkedHashMap;

public class FirstRepeatedCharacterInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str= "Gunnaseekar";
		char [] charArray= str.toLowerCase().toCharArray();
		System.out.println(charArray);
		
		LinkedHashMap<Character, Integer> hm= new LinkedHashMap<Character, Integer>();
		
		
		for( char  c :charArray) {
			
			hm.put(c, hm.getOrDefault(c, 0)+1);
		
			
		}
		System.out.println("After finding each character count: "+hm);
		for(  char  ch :  hm.keySet()) {
			if (hm.get(ch)>1) {
				
				System.out.println("first repating char is: "+ch);
				//return;
				break;
			}
//			else {
//				System.out.println(ch+ "is Not repating character");
//			}
		}
		
	}

}
