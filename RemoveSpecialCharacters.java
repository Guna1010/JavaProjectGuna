package program.learn.com;

public class RemoveSpecialCharacters {


	static void builinMethod(){
		String str="Gunasekar@1995#$";


		// remove everything except alphabates and number
		System.out.println("remove all except alphabates & number-->"+ str.replaceAll("[^a-zA-Z0-9]", ""));
		// remove everything except alphabates
		System.out.println("remove all except alphabates only--> "+ str.replaceAll("[^a-zA-Z]", ""));

		// remove everything except special characters
		System.out.println("remove all except special characters only--> "+ str.replaceAll("[a-zA-Z0-9]", ""));

		//^---except meaning

	}


	static void Count_eachletter_digits_specialcharacter() {
		String str="Gunasekar!1995";
		int alphabates=0;
		int numbers=0;
		int special=0;

		for(char c  : str.toLowerCase().toCharArray()) {

			if (Character.isLetter(c)) {
				alphabates++;
			}
			else if (Character.isDigit(c)) {
				numbers++;
			}
			else {
				special++;
			}

		}

		System.out.println("Alphabates= "+alphabates+ ";"+ "Numbers="+ numbers+ "; "+ "Special characters = "+special);



	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		builinMethod();
		Count_eachletter_digits_specialcharacter();
	}

}
