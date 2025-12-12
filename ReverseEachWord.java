package program.learn.com;

public class ReverseEachWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str= "Gunasekar is my friend";
		String [] stringArray= str.split(" ");
		String reverseword="";

		for (int i = stringArray.length-1; i>=0 ; i--) {
			reverseword=reverseword+ " "+stringArray[i];				
		}

		System.out.println("reverse each word: "+reverseword);
	}

}
