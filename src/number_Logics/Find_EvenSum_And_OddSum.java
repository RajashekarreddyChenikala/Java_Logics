package number_Logics;

public class Find_EvenSum_And_OddSum {

	public static void main(String[] args) {
		// Find Even and Odd sum in a given number

		int num = 32451; // Even sum = 2+4 =6 Odd Sum= 3+5+1 =9

		int evenSum = 0;

		int oddSum = 0;

		int size = String.valueOf(num).length();

		for (int i = 0; i < size; i++) {
			int reminder = num % 10;
			if (reminder % 2 == 0) {
				evenSum = evenSum + reminder;
			} else {
				oddSum = evenSum + reminder;
			}
			num = num / 10;
		}
		System.out.println("Even Sum: " + evenSum + "\nOdd Sum : " + oddSum);
	}

}
