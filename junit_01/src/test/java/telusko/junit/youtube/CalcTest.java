package telusko.junit.youtube;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class CalcTest {

	@Test
	public void testDivide() {
		Calc calc = new Calc();
		int actual = calc.divide(10, 5);
		int expectedResult = 2;
		assertEquals(expectedResult, actual);
	}

}
