package telusko.junit.youtube;

import java.util.Arrays;

public class ArrayOperations {

	public int[] sorted(int[] arr) {
//		if (arr == null) {
//			return null; // Handle null input
//		}

		// Create a copy of the original array
		int[] arrCopy = Arrays.copyOf(arr, arr.length);

		// Sort the copy
		Arrays.sort(arrCopy);

		return arrCopy;
	}
}
