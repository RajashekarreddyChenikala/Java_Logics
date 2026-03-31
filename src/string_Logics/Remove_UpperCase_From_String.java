package string_Logics;

public class Remove_UpperCase_From_String {

	public static void main(String[] args) {
		// Remove Upper case from String

		String name = "Hello World"; // ello orld

		for (int i = 0; i < name.length(); i++) {
			char ch = name.charAt(i);
			if (ch >= 'a' && ch <= 'z' || ch == ' ') {
				System.out.print(ch);
			}
		}

	}

}
