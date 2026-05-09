import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ar.edu.unq.po2.tp3.Pointer;
import ar.edu.unq.po2.tp3.Rectangle;

class RectangleTestCase {
	Pointer vertexOrigin;
	Rectangle rectangle;
	
	@BeforeEach
	public void setUp() {
		//Se situa el rectangulo a partir de un vertice inicial en un eje cartesiano(1,1)
		vertexOrigin = new Pointer(1,1);
		
		//Se crea un rectangulo tomando el vertice inicial recien creado y la longitd de la base y la altura respectivamente.
		rectangle = new Rectangle(vertexOrigin, 4,2);
	}
	
	@Test
	public void testAreaCalculation() {
		//El area de un rectangulo se calcula multiplicando la base por la altura
		//En este caso seria 4*2=8
		assertEquals(8,rectangle.getArea());
	}
	
	@Test
	public void testPerimeterCalculation() {
		//El perimetro de un rectangulo es la suma de todos sus lados
		//Al ser un rectangulo se asume que su perimetro es:
		//base *2 + altura *2
		//En este caso seria 4*2 + 2*2
		//El perimetro en este caso seria 12
		assertEquals(12, rectangle.getPerimeter());
	}
	
	@Test
	public void testOrientationLogic(){
		//Si la base es mas grande que la altura entonces podemos decir que el rectangulo es horizontal
		assertEquals("horizontal", rectangle.getOrientation());
	}

}
