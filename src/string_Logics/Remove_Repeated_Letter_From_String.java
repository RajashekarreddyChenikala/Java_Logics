package string_Logics;

import java.util.LinkedHashSet;
import java.util.Set;

public class Remove_Repeated_Letter_From_String {

	public static void main(String[] args) {
		// Remove Repeated Letter From String

		String name = "PROGRAMMING"; // PROGAMIN

		char[] ch = name.toCharArray();

		Set<Character> set = new LinkedHashSet<>();

		for (int i = 0; i < ch.length; i++) {
			set.add(ch[i]);
		}

		for (char c : set) {
			System.out.print(c); // PROGAMIN
		}

		// *******************************************************************
		System.out.println();

		String word = "PROGRAMMING"; // PROGAMIN

		String result = "";

		for (int i = 0; i < word.length(); i++) {
			
			char c=word.charAt(i);
			boolean found = false;

			for (int j = 0; j < result.length(); j++) {
				if (result.charAt(j)==c) {
					found = true;
					break;
				}
			}

			if (!found) {
				result += c;
			}
		}
		System.out.print(result);

	}

}
