package number_Logics;

public class Check_Even_Or_Odd_Number {

	public static void main(String[] args) {
		// Check given number is even or odd

		int num = 6; // Even

		if (num % 2 == 0) {
			System.out.println(num + " is Even Number");
		} else {
			System.out.println(num + " is Odd Number");
		}

		// ************************************************

		// Print even or odd numbers between 1 to 100

		System.out.print("Even Numbers : ");
		for (int i = 1; i <= 100; i++) {
			if (i % 2 == 0) {
				System.out.print(i + " ");
			}
		}
		System.out.println();
		System.out.print("Odd Numbers : ");
		for (int i = 1; i <= 100; i++) {
			if (i % 2 != 0) {
				System.out.print(i + " ");
			}
		}

	}

}
