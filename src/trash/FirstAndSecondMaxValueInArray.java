package trash;

public class FirstAndSecondMaxValueInArray {

	public static void main(String[] args) {
		int[] nums = { 10, 20, 40, 30, 40, 5 };
		int firstMax = 0;
		int secondMax = 0;

		for (int i = 0; i < nums.length; i++) {
			if (nums[i] > firstMax) { // If the current number is greater than firstLargest, update both
				secondMax = firstMax;
				firstMax = nums[i];

			} else if (nums[i] > secondMax && (firstMax != nums[i])) { // Else if the current number is greater than
																		// secondLargest (but not equal to
																		// firstLargest), update secondLargest
				secondMax = nums[i];
			}
		}
		System.out.println("First Max Value: " + firstMax + "\nSecond Max Value : " + secondMax);
	}

}
