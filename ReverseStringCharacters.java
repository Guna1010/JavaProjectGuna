package program.learn.com;

public class ReverseStringCharacters {


	void reverseString(String str) {
		//String str= "Gunasekar";
		String reversed="";
		char[] characterArray=str.toCharArray();
		for (int i = characterArray.length-1; i>=0 ; i--) {
			reversed=reversed+characterArray[i];
		}
		System.out.println("Reversed String is: " + reversed);
		//return reversed;
	}

	public static void main(String[] args) {

		ReverseStringCharacters rs= new ReverseStringCharacters();
		rs.reverseString("Gunasekar");
	}
}