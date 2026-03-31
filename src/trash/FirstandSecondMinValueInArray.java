package trash;

public class FirstandSecondMinValueInArray {

	public static void main(String[] args) {
		int[] nums = { 10, 20, 5, 40, 30, 5 };

		int firstMin = Integer.MAX_VALUE;
		int secondMin = Integer.MAX_VALUE;

		for (int i = 0; i < nums.length; i++) {
			if (nums[i] < firstMin) { // If the current number is smaller than firstSmallest
				secondMin = firstMin;
				firstMin = nums[i];
			} else if (nums[i] < secondMin && (nums[i] != firstMin)) { // Else if the current number is greater than
																		// firstSmallest but smaller than secondSmallest
				secondMin = nums[i];
			}
		}
		System.out.println("First Min Value: " + firstMin + "\nSecond Min Value : " + secondMin);

	}

}
