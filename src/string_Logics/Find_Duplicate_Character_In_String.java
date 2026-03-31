package string_Logics;

public class Find_Duplicate_Character_In_String {

	public static void main(String[] args) {
		// Find Duplicate Character in a String
		String name = "testt"; // t

		String duplicates = "";

		for (int i = 0; i < name.length(); i++) {

			for (int j = i + 1; j < name.length(); j++) {
				if (name.charAt(i) == name.charAt(j)) {
					if (duplicates.indexOf(name.charAt(i)) == -1) {
						duplicates += name.charAt(i);
					}

					break;
				}
			}
		}
		System.out.println(duplicates);

	}

}
