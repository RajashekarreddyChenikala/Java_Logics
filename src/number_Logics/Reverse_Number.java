package number_Logics;

public class Reverse_Number {

	public static void main(String[] args) {
		// Reverse a given number

		int num = 123456;

		String n = String.valueOf(num);

		String result = "";

		for (int i = n.length() - 1; i >= 0; i--) {
			result = result + n.charAt(i);
		}

		System.out.println(Integer.valueOf(result));

		// ***********************************************************

		int num1 = 123456;

		int reminder = 0;

		int reverseNum = 0;

		int size = String.valueOf(num1).length();

		for (int i = 0; i < size; i++) {
			reminder = num % 10;

			reverseNum = reverseNum * 10 + reminder;

			num = num / 10;
		}

		System.out.println(reverseNum);
	}

}
