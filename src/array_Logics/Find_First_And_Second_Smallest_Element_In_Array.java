package array_Logics;

public class Find_First_And_Second_Smallest_Element_In_Array {

	public static void main(String[] args) {
		// Find First and Second Smallest elements in an Array

		int[] nums = { 20, 30, 10, 10, 50, 40 }; // First smallest = 10 Second Largest = 20

		int firstSmallest = Integer.MAX_VALUE;
		int secondSmallest = Integer.MAX_VALUE;

		for (int i = 0; i < nums.length; i++) {
			if (nums[i] < firstSmallest) {
				secondSmallest = firstSmallest;
				firstSmallest = nums[i];
			} else if (nums[i] < secondSmallest && nums[i] != firstSmallest) {
				secondSmallest = nums[i];
			}
		}
		System.out.println("First Smallest : " + firstSmallest + "\nSecond Smallest : " + secondSmallest);

	}

}
