package string_Logics;

public class Remove_Digits_From_String {

	public static void main(String[] args) {
		// Remove Digits From a String

		String name = "java158"; // java

		for (int i = 0; i < name.length(); i++) {
			if (!(name.charAt(i) >= '0' && name.charAt(i) <= '9')) {
				System.out.print(name.charAt(i));
			}
		}

	}

}
