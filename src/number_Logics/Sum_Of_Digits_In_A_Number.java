package number_Logics;

public class Sum_Of_Digits_In_A_Number {

	public static void main(String[] args) {
		// Sum of digits in a given number

		int num = 1234; // 1+2+3+4=10

		int size = String.valueOf(num).length();

		int reminder = 0;

		int sum = 0;

		for (int i = 0; i < size; i++) {
			reminder = num % 10;

			sum = sum + reminder;

			num = num / 10;
		}

		System.out.println("Sum : " + sum);

	}

}
