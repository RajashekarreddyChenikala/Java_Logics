package number_Logics;

public class Swapping_Two_Numbers_Without_Using_Third_Variable {

	public static void main(String[] args) {
		// Swapping Two Numbers Without Using Third Variable

		int a = 5;
		int b = 10;

		a = a + b; // a = 5+10 = 15;
		b = a - b; // b = 15-10 = 5;
		a = a - b; // a = 15-5 = 10;

		System.out.println("a = " + a + "\nb = " + b);

	}

}
