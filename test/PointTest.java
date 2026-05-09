import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ar.edu.unq.po2.tp3.Pointer;


public class PointTest {
	Pointer point2;
	Pointer point0;
	
	@BeforeEach
	public void setUp() {
		point2 = new Pointer(2, 4);
		point0 = new Pointer();
	}
	
	@Test
	public void testMovedPoint() {
		assertEquals(2, point2.getX());
		assertEquals(4, point2.getY());
		
		point2.move(-1, -2);
		
		assertEquals(1, point2.getX());
		assertEquals(2, point2.getY());
	}
	
	//Este test demuestra que no cumple al 100% con la consigna que pedia un punto nuevo en base a 2.
	//Este test demuestra como uno de los puntos suma los valores x e y del otro punto. No hace un nuevo punto.
	@Test 
	public void testSumPoints() {
		//point2 suma valores de point0 (0 y 0)
		point2.mergePoint(point0);
		assertEquals(2, point2.getX());
		assertEquals(4, point2.getY());
		
		//point0 se mueve a (1,1) y suma (2,4) = (3,5)
		point0.move(1, 1);
		point0.mergePoint(point2);
		assertEquals(3, point0.getX());
		assertEquals(5, point0.getY());
	}
}
