package program.learn.com;

import java.util.Arrays;

public class Anagram {

	static void usingSTringMethod(String str1, String str2) {
		//		String str1="Gunasekar";
		//		String str2= "unasekar";

		char[] c1= str1.toLowerCase().toCharArray();
		char[] c2= str2.toLowerCase().toCharArray();

		Arrays.sort(c1);
		Arrays.sort(c2);
		if(c1.length!=c2.length) {
			System.out.println("Length not matching so Both string NOT anagram");

		}
		else if (Arrays.equals(c1, c2)) {

			System.out.println("Both string anagram");

		}
		else {
			System.out.println("Both string NOT anagram");

		}
	}


			public static void main(String[] args) {
				// two string
				usingSTringMethod("Gunasekar", "unasgekar");
			}

		}
