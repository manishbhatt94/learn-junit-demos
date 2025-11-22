package telusko.junit.youtube;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ArrayOperationsTest {

	@Test
	void testSorted() {
		ArrayOperations arrayOps = new ArrayOperations();
		int[] arr = { 9, 1, 5, 3, 7 };
		int[] expected = { 1, 3, 5, 7, 9 };

		assertArrayEquals(expected, arrayOps.sorted(arr));
	}

	@Test
	void testSorted_Exception() {
		ArrayOperations arrayOps = new ArrayOperations();

		assertThrows(NullPointerException.class, () -> arrayOps.sorted(null));
	}

}
