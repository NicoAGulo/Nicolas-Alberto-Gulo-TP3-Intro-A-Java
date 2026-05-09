import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ar.edu.unq.po2.tp3.Multiples;


public class MultiplesTestCase {
	private Multiples multiples;
	
	/**
	 * Crea un escenario de test básico, que consiste en un buscador del numero con
	 * mas digitos pares en un array de 10 numeros.
	 *
	 * @throws Exception
	 */

	@BeforeEach
	public void setUp() throws Exception {
		multiples = new Multiples();
		
	}
	
	@Test
	public void testMultiples() {
		Integer expectedValue = 999;
		Integer firstInputValue = 3;
		Integer secondInputValue = 9;
		
//		Integer lowerBound = 0;
//		Integer upperBound = 1000;
		
		assertEquals(expectedValue, multiples.greatestMultipleInRange(firstInputValue, secondInputValue));
	}

}
