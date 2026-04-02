package number_Logics;

public class Armstrong_Number {

	public static void main(String[] args) {
		// Armstrong Number - Sum of the cubes of the digit is equal to given number

		int num = 153; // 1^3=1 , 5^3=125 , 3^3=27 // [ 1+ 125 + 27 = 153 ]

		int no = String.valueOf(num).length();
		int temp = num;

		int reminder = 0;
		int cube = 0;
		int sum = 0;

		for (int i = 0; i < no; i++) {
			reminder = num % 10;

			cube = reminder * reminder * reminder;
			sum = sum + cube;

			num = num / 10;
		}

		if (sum == temp) {
			System.out.println(sum + " is a Armstrong Number");
		} else {
			System.out.println(sum + " is not a Armstrong Number");
		}

	}

}
