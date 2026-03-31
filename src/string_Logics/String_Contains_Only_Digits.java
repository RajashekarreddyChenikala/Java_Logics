package string_Logics;

public class String_Contains_Only_Digits {

	public static void main(String[] args) {
		// String Contains Only Digits?

		String str = "123a"; // False

		boolean result = false;

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch >= '0' && ch <= '9') {
				result = true;
			} else {
				result = false;
			}
		}
		System.out.print(result);
	}

}
