package string_Logics;

public class Count_Vowels_And_Consonants_In_String {

	public static void main(String[] args) {
		// Count Vowels And Consonants In String

		String name = "Automation";

		name = name.toLowerCase();
		System.out.println(name);
		int vowelCount = 0;
		int ConsonantCount = 0;

		for (int i = 0; i < name.length(); i++) {
			char ch = name.charAt(i);

			if (ch >= 'a' && ch <= 'z') {
				if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
					vowelCount++;
				} else {
					ConsonantCount++;
				}
			}

		}
		System.out.print("Vowels: " + vowelCount + ", Consonants: " + ConsonantCount);

	}

}
