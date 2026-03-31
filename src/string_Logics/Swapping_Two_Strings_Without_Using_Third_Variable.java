package string_Logics;

public class Swapping_Two_Strings_Without_Using_Third_Variable {

	public static void main(String[] args) {
		// Swapping Two Strings Without Using Third Variable

		String a = "Hello"; // a = Chenikala
		String b = "Chenikala"; // b = Hello

		a = a + b; // a=HelloChenikala
		b = a.substring(0, a.length() - b.length()); // (0, 14-9) = a.substring(0, 5); // Hello
		a = a.substring(b.length()); // a.substring(5); // Chenikala

		System.out.println("a = " + a + "\nb = " + b);
	}

}
