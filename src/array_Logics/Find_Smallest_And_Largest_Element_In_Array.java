package array_Logics;

public class Find_Smallest_And_Largest_Element_In_Array {

	public static void main(String[] args) {
		// Find smallest and largest element in an Array

		int[] nums = { 20, 30, 10, 50, 40 }; // Smallest = 10 Largest= 50

		int smallestNum = nums[0];
		int largestNum = nums[0];

		for (int i = 0; i < nums.length; i++) {
			if (nums[i] > largestNum) {
				largestNum = nums[i];
			} else if (nums[i] < smallestNum) {
				smallestNum = nums[i];
			}
		}
		System.out.println("Smallest Element : " + smallestNum + "\nLargest Element : " + largestNum);
	}

}
