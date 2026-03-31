package string_Logics;

import java.util.HashMap;
import java.util.Map;

public class Count_Frequency_of_Each_Character_In_String {

	public static void main(String[] args) {

		String str = "aabbcdd"; // a2 b2 c1 d2

		// char[] arr = str.toCharArray();

		Map<Character, Integer> map = new HashMap<>();

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		for (Map.Entry<Character, Integer> entry : map.entrySet()) {
			System.out.print(entry.getKey() + "" + entry.getValue() + " ");
		}

	}

}
