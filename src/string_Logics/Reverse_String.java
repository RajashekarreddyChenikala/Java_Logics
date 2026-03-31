package string_Logics;

public class Reverse_String {

	public static void main(String[] args) {
		// Reverse String

		String name = "Chenikala"; // alakinehC

		for (int i = name.length() - 1; i >= 0; i--) { // (int i = 9 - 1; i >= 0; i--)
			System.out.print(name.charAt(i));
		}

	}

}
