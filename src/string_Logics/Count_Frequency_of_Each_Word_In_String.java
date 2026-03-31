package string_Logics;

import java.util.HashMap;
import java.util.Map;

public class Count_Frequency_of_Each_Word_In_String {

	public static void main(String[] args) {

		String str = "cat dog cat"; // cat2 dog1

		String[] words = str.split(" ");

		Map<String, Integer> map = new HashMap<>();

		for (int i = 0; i < words.length; i++) {
			String ch = words[i];
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		for (Map.Entry<String, Integer> entry : map.entrySet()) {
			System.out.print(entry.getKey() + entry.getValue() + " ");
		}

	}

}
