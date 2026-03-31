package string_Logics;

public class Replace_Words_In_String {

	public static void main(String[] args) {

		String str = "I like tea"; // 'tea' 'java' // I like java

		str = str.replace("tea", "java");

		System.out.println(str);

		// **************************************

		String str1 = "I like tea";

		String[] arr = str.split(" ");

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == "tea") {
				arr[i] = "java";
			}
			System.out.print(arr[i]+" ");
		}
	}

}
