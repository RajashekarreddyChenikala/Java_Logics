package number_Logics;

public class Factorial_Of_Number {

	public static void main(String[] args) {
		// Factorial of a number means multiplying that number by all the positive
		// integers less than it, down to 1.

		int num = 5; // 5!=5*4*3*2*1=120
		int fact = 1;
		for (int i = 1; i <= num; i++) {
			fact = fact * i;
		}
		System.out.println(fact);
	}

}
