package telusko.junit.youtube;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ShapesTest {

	Shapes shapes;

	@BeforeEach
	void setup() {
		shapes = new Shapes();
	}

	@Test
	void testComputeSquareArea() {

		assertEquals(576, shapes.computeSquareArea(24));
	}

	@Test
	void testComputeCircleArea() {

		assertEquals(78.5, shapes.computeCircleArea(5), "Area of circle calculation is wrong");
	}

	@Test
	void testComputeCircleArea_Supplier() {

		assertEquals(78.5, shapes.computeCircleArea(5), () -> "Area of circle calculation is wrong");
	}

}
