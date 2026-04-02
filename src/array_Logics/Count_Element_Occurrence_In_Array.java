package array_Logics;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Count_Element_Occurrence_In_Array {

	public static void main(String[] args) {
		// Count the element occurrence in a give Array

		int[] nums = { 10, 20, 10, 30, 20, 40 };

		Map<Integer, Integer> map = new LinkedHashMap<>();

		for (int i = 0; i < nums.length; i++) {
			int no = nums[i];
			map.put(no, map.getOrDefault(no, 0) + 1);
		}

		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			System.out.print(entry.getKey() + ":" + entry.getValue() + " ");
		}

	}

}
