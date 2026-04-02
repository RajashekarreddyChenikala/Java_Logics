package array_Logics;

import java.util.Arrays;

public class Check_Equality_Of_Two_Arrays {

	public static void main(String[] args) {
		// Check given two arrays are equal or not

		int[] arr1 = { 10, 20, 30, 40 };

		int[] arr2 = { 10, 20, 30, 40 };

		// System.out.println(Arrays.equals(arr1, arr2));

		boolean isEqual = true;

		if (arr1.length != arr2.length) {
			isEqual = false;
		}

		for (int i = 0; i < arr1.length; i++) {
			if (arr1[i] != arr2[i]) {
				isEqual = false;
			}
		}

		if (isEqual) {
			System.out.println("Arrays are Equal");
		} else {
			System.out.println("Arrays are not Equal");
		}

	}

}
