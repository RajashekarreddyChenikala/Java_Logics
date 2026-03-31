package string_Logics;

public class Remove_LowerCase_From_String {

	public static void main(String[] args) {
		// Remove Lower case from String

		String name = "Hello World"; // H W

		for (int i = 0; i < name.length(); i++) {
			char ch = name.charAt(i);

			if (ch >= 'A' && ch <= 'Z' || ch == ' ') {
				System.out.print(ch);
			}
		}

	}

}
