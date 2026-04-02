package string_Logics;

public class Check_If_String_Is_Palindrome {

	public static void main(String[] args) {
		// Palindrome - Given String is equal to Reverse String

		String str = "madam";

		String temp = "";

		for (int i = str.length() - 1; i >= 0; i--) {
			temp = temp + str.charAt(i);
		}

		if (temp.equals(str)) {
			System.out.println(str + " is a Palindrome");
		} else {
			System.out.println(str + " is not a Palindrome");
		}
	}
}
