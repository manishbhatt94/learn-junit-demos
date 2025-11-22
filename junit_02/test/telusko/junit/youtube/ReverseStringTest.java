package telusko.junit.youtube;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class ReverseStringTest {

	@Test
	public void testReverseString() {
		ReverseString reverse = new ReverseString();
		assertEquals("avaJ", reverse.reverseString("Java"));
	}

}
