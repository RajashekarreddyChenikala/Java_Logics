package string_Logics;

public class Remove_Special_Characters_From_String {

	public static void main(String[] args) {
		// Remove Special Characters From String

		String word = "Hi! @Home"; // Hi Home

		for (int i = 0; i < word.length(); i++) {
			char ch = word.charAt(i);
			if (ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z' || ch == ' ') {
				System.out.print(ch);
			}
		}

	}

}
