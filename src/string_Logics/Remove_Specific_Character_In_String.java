package string_Logics;

public class Remove_Specific_Character_In_String {

	public static void main(String[] args) {

		String str = "Accenture"; // 'e' // Accntur

		for (int i = 0; i < str.length(); i++) {
			if (str.charAt(i) != 'e') {
				System.out.print(str.charAt(i));
			}
		}
	}

}
