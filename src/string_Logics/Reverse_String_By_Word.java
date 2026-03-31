package string_Logics;

public class Reverse_String_By_Word {

	public static void main(String[] args) {
		// Reverse a String By Word Wise

		String name = "Raja Shekar Reddy"; // Reddy Shekar Raja

		String[] nameArray = name.split(" ");

		for (int i = nameArray.length - 1; i >= 0; i--) { // (int i = 3 - 1; i >= 0; i--)
			System.out.print(nameArray[i] + " ");
		}

	}

}
