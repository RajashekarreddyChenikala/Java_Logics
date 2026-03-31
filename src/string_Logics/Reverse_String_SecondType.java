package string_Logics;

public class Reverse_String_SecondType {

	public static void main(String[] args) {
		// Reverse String

		String name = "Hello World"; // "olleH dlroW"

		String[] arr = name.split(" ");

		for (String a : arr) {
			for (int i = a.length() - 1; i >= 0; i--) {
				System.out.print(a.charAt(i));
			}
			System.out.print(" ");
		}
	}

}
