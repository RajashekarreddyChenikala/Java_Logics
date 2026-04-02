package array_Logics;

public class Extract_Even_And_Odd_Numbers_In_Array {

	public static void main(String[] args) {
		// Find even and odd numbers in a given Array

		int[] nums = { 10, 15, 20, 25, 30, 35 };

		for (int i = 0; i < nums.length; i++) {
			if (nums[i] % 2 == 0) {
				System.out.print(nums[i] + " ");
			}
		}
		System.out.println();
		for (int i = 0; i < nums.length; i++) {
			if (nums[i] % 2 != 0) {
				System.out.print(nums[i] + " ");
			}
		}

	}

}
