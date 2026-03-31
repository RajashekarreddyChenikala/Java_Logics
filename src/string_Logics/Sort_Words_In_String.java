package string_Logics;

import java.util.Set;
import java.util.TreeSet;

public class Sort_Words_In_String {

	public static void main(String[] args) {

		String str = "Mango Banana Apple"; // Apple Banana Mango

		String[] arr = str.split(" ");

		Set<String> set = new TreeSet<>();

		for (int i = 0; i < arr.length; i++) {
			set.add(arr[i]);
		}

		for (String s : set) {
			System.out.print(s + " ");
		}

	}

}
