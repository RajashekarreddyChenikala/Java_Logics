package string_Logics;

public class Remove_White_Spaces_From_String {

	public static void main(String[] args) {
		// Remove White Spaces From String

		String word = "J a v a"; // Java

		String result = "";

		for (int i = 0; i < word.length(); i++) {
			char c = word.charAt(i);
			if (c != ' ') {
				result = result + c;
			}
		}
		System.out.print(result);

	}

}
