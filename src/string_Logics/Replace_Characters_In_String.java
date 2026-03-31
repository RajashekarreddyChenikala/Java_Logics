package string_Logics;

public class Replace_Characters_In_String {

	public static void main(String[] args) {
		String str = "apple"; // 'p' 'z' // azzle

		str = str.replace("p", "z");

		System.out.println(str);

		// ***********************************************

		String str1 = "apple";

		char[] arr = str1.toCharArray();

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == 'p') {
				arr[i] = 'z';
			}
			System.out.print(arr[i]);
		}

	}

}
