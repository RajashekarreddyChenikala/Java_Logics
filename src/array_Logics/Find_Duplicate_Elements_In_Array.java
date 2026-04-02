package array_Logics;

public class Find_Duplicate_Elements_In_Array {

	public static void main(String[] args) {
		// Find duplicate elements in a given Array

		int[] nums = { 10, 20, 10, 30, 20, 40 };

		for (int i = 0; i < nums.length; i++) {
			for (int j = i + 1; j < nums.length; j++) {
				if (nums[i] == nums[j]) {
					System.out.print(nums[i]);
					break; // break to avoid printing same duplicate multiple times
				}
			}
		}

	}

}
