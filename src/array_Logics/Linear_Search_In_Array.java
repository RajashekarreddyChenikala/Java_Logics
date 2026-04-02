package array_Logics;

public class Linear_Search_In_Array {

	public static void main(String[] args) {
		// Linear search means checking each element one by one until the target is
		// found

		int[] nums = { 10, 20, 40, 30, 50, 60 };

		int target = 30; // Element 30 is found at index : 3

		boolean found = false;

		for (int i = 0; i < nums.length; i++) {
			if (nums[i] == target) {
				System.out.print("Element " + target + " is found at index : " + i);
				found = true;
				break;
			}
		}
		if (!found) {
			System.out.print("Element " + target + " is not found");
		}

	}

}
