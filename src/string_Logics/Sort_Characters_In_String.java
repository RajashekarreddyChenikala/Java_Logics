package string_Logics;

import java.util.Set;
import java.util.TreeSet;

public class Sort_Characters_In_String {

	public static void main(String[] args) {

		String str = "rock"; // ckor

		char[] ch = str.toCharArray();

		Set<Character> set = new TreeSet<>();

		for (int i = 0; i < ch.length; i++) {
			set.add(ch[i]);
		}

		for (char c : set) {
			System.out.print(c);
		}

	}

}
