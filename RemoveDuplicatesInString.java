package program.learn.com;


import java.util.LinkedHashSet;

public class RemoveDuplicatesInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str= "Gunasekarkuppan";
		StringBuffer noDuplicates= new StringBuffer("");

		char [] charArray = str.toLowerCase().toCharArray();
		LinkedHashSet<Character> hs= new LinkedHashSet<Character>();

		for(char c: charArray) {
			hs.add(c);

		}
		System.out.println("Duplicates Removed: "+hs);

		for( char ch :hs) {
			noDuplicates.append(ch);

		}
		System.out.println("String buffer after removed duplicate: "+noDuplicates);
	}

}
