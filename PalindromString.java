package program.learn.com;

public class PalindromString {

	
	static void palindrome(String name) {
		
		String givestr= name;
		String reversed="";
		char  [] charArray= givestr.toLowerCase().replaceAll("\\s", "").toCharArray();
		
		for(int i =charArray.length-1; i>=0; i--) {
			
		reversed= reversed+	charArray[i];
		}
		
		if (reversed.equalsIgnoreCase(givestr)) {
		System.out.println("given string is palindrom");
		}
		else {
			System.out.println("given string is not a  palindrom");
		}

	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		palindrome("Madam");
		palindrome("Guna");
		}

}
