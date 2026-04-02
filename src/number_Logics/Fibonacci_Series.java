package number_Logics;

public class Fibonacci_Series {

	public static void main(String[] args) {
		// Fibonacci Series : 1 2 3 5 8 13 21 (Sum of two numbers equal to third number)
		// (1+2=3, 2+3 =5, 3+5=8)

		int f1 = 1;
		int f2 = 2;
		System.out.print(f1 + "  " + f2 + "  ");

		for (int i = 0; i < 5; i++) {
			int f3 = f1 + f2; // f3 = 1+2 =3
			System.out.print(f3 + "  ");
			f1 = f2; // f1 = 2
			f2 = f3; // f2 = 3
		}

	}

}
