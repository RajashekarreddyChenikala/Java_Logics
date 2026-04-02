package array_Logics;

public class Sort_Array {

	public static void main(String[] args) {
		// Sort given Array

		int[] nums = { 50, 20, 10, 30, 5 }; // 5, 10, 20, 30, 50

		for (int i = 0; i < nums.length; i++) {
			for (int j = i + 1; j < nums.length; j++) {
				if (nums[i] > nums[j]) {
					int temp = nums[i]; // Store nums[i] in a temporary variable temp
					nums[i] = nums[j]; // Assign nums[j] to nums[i]
					nums[j] = temp; // Assign temp (old nums[i]) to nums[j]
				}
			}
		}
		for (int no : nums) {
			System.out.print(no + " ");
		}
	}

}
