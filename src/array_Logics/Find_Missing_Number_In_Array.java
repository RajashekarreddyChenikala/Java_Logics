package array_Logics;

public class Find_Missing_Number_In_Array {

	public static void main(String[] args) {
		// Find missing number in a given Array

		int[] nums = { 1, 2, 3, 5, 6 }; // 4

		int n = nums.length + 1;

		int expectedSum = n * (n + 1) / 2;

		int actualSum = 0;

		for (int no : nums) {
			actualSum = actualSum + no;
		}

		int missingNum = expectedSum - actualSum;

		System.out.println("Missing Number is : " + missingNum);

		// ****************************************************************

		int[] nums1 = { 5, 6, 8, 9 }; // 7
		int actSum = 0;
		int expSum = 0;

		int min = nums1[0];
		int max = nums1[0];

		for (int i = 0; i < nums1.length; i++) {
			if (nums1[i] > max) {
				max = nums1[i];
			} else if (nums1[i] < min) {
				min = nums1[i];
			}
			actSum = actSum + nums1[i];
		}

		for (int i = min; i <= max; i++) {
			expSum = expSum + i;
		}
		
		int missingNumber = expSum - actSum;

		System.out.println("Missing Number is : " + missingNumber);
	}

}
