package array_Logics;

public class Sum_Of_Array_Elements {

	public static void main(String[] args) {
		// Find sum of elements in an Array

		int[] nums = { 10, 20, 30, 40 }; // 100

		int sum = 0;

		for (int i = 0; i < nums.length; i++) {
			sum = sum + nums[i];
		}
		System.out.println("Sum : " + sum);

	}

}
