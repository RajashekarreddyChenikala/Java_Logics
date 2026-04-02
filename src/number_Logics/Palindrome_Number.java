package number_Logics;

public class Palindrome_Number {

	public static void main(String[] args) {
		// Palindrome Number - Given number equal to Reverse Number

		int num = 1441;

		int temp = num;
		int revNo = 0;

		int reminder;

		int no = String.valueOf(num).length();

		for (int i = 0; i < no; i++) {
			reminder = num % 10;
			revNo = revNo * 10 + reminder;
			num = num / 10;

		}
		if (revNo == temp) {
			System.out.println(temp + " is a Palindrome");
		} else {
			System.out.println(temp + " is not a Palindrome");
		}

	}

}
