package number_Logics;

public class Count_Of_Digits_In_Number {

	public static void main(String[] args) {
		// Count of digits in a given number

		int num = 123456; // count=6

		String no = String.valueOf(num);

		System.out.println("Count : " + no.length());

		// ***********************************************

		int count = 0;

		for (int i = 0; i < no.length(); i++) {
			count++;
		}

		System.out.println("Count : " + count);

		// ************************************************

		int count1 = 0;

		while (num != 0) {
			num = num / 10;

			count1++;
		}

		System.out.println("Count : " + count1);
	}

}
