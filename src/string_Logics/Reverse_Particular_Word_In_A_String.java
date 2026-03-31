package string_Logics;

public class Reverse_Particular_Word_In_A_String {

	public static void main(String[] args) {
		// Reverse Particular Word in a String

		String name = "Chenikala Raja Shekar Reddy"; // Chenikala Raja rakehS Reddy

		String[] nameArray = name.split(" ");

		for (String n : nameArray) {
			String reverse = "";
			if (n.equals("Shekar")) {
				for (int i = n.length() - 1; i >= 0; i--) {
					reverse = reverse + n.charAt(i); // System.out.print(n.charAt(i));
				}
				System.out.print(reverse + " ");
			} else {
				System.out.print(n + " ");
			}
		}

	}

}
