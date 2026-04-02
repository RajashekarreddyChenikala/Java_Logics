package array_Logics;

public class Find_First_And_Second_Largest_Element_In_Array {

	public static void main(String[] args) {
		// Find First and Second largest elements in an Array

		int[] nums = { 20, 30, 10, 50, 50, 40 }; // First Largest = 50 Second Largest = 40

		int firstLargest = 0;

		int secondLargest = 0;

		for (int i = 0; i < nums.length; i++) {
			if (nums[i] > firstLargest) {
				secondLargest = firstLargest;
				firstLargest = nums[i];
			} else if (nums[i] > secondLargest && nums[i] != firstLargest) {
				secondLargest = nums[i];
			}
		}
		System.out.println("First Largest : " + firstLargest + "\nSecond Largest : " + secondLargest);

	}

}
