package number_Logics;

public class Prime_Number {

	public static void main(String[] args) {
		// Prime number

		int num = 41;

		int count = 0;

		for (int i = 1; i <= num; i++) {
			if (num % i == 0) {
				count++;
			}
		}

		if (count == 2) {
			System.out.println("Prime Number");
		} else {
			System.out.println("Not a Prime Number");
		}

		// ********************************************************

		// Print Prime numbers between 1 to 100

		for (int i = 2; i <= 100; i++) {
			int count1 = 0;
			for (int j = 1; j <= i; j++) {
				if (i % j == 0) {
					count1++;
				}
			}
			if (count1 == 2) {
				System.out.print(i + " ");
			}

		}

	}

}
