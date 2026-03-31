package trash;

public class MinAndMaxValueInArray {

	public static void main(String[] args) {
		int[] arr = { 10, 20, 40, 30, 5 };

		int max = arr[0];
		int min = arr[0];

		for (int i = 1; i < arr.length; i++) {
			if (arr[i] < min) {
				min = arr[i];
			} else if (arr[i] > max) {
				max = arr[i];
			}
		}
		System.out.println("Max : " + max + "\nMin : " + min);
	}

}
