package array_Logics;

public class Remove_Duplicates_From_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] nums = { 10, 20, 10, 30, 20, 40 };

		for (int i = 0; i < nums.length; i++) {

			if (nums[i] == -1) {
				continue; // skip already marked duplicates
			}
			for (int j = i + 1; j < nums.length; j++) {
				if (nums[i] == nums[j]) {
					nums[j] = -1; // mark duplicate
				}
			}
			System.out.print(nums[i] + " ");
		}

	}

//	Array: {10, 10, 20, 10, 30, 20, 40}
//	First 10 at index 0 → inner loop marks later 10s as -1.
//	Array becomes {10, -1, 20, -1, 30, 20, 40}.
//	When i = 1, nums[1] == -1 → continue; skips it.
//	Same for i = 3 (another -1).
//	Only the first occurrence of each number gets printed.
//
//	✅ In short:
//	if (nums[i] == -1) continue; means “ignore this element because it’s already identified as a duplicate.”
//
//	Would you like me to also show how to replace -1 with a more flexible marker (like a boolean visited array) so you don’t risk clashing with real data values (e.g., if -1 could be a valid number in your array)?

}
