import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ar.edu.unq.po2.tp3.Multioperator;

class MultioperatorTestCase {
	private Multioperator multioperator;
	
	@BeforeEach
	public void setUp() throws Exception {
		List<Integer> numbersTest = new ArrayList<Integer>();
		multioperator = new Multioperator();
		
		numbersTest.add(2);
		numbersTest.add(4);
		numbersTest.add(6);
		
		multioperator.setNumbers(numbersTest);
	}
	
	@Test
	void testSumAll() {
		assertEquals(12, multioperator.sumAll());
	}
	
	@Test
	void testDiffAll() {
		assertEquals(-8, multioperator.diffAll());
	}
	
	@Test
	void testMultiplyAll() {
		assertEquals(48, multioperator.multiplyAll());
	}

}


//public class MultiplesTestCase {
//	private Multiples multiples;
//	
//	/**
//	 * Crea un escenario de test básico, que consiste en un buscador del numero con
//	 * mas digitos pares en un array de 10 numeros.
//	 *
//	 * @throws Exception
//	 */
//
//	@BeforeEach
//	public void setUp() throws Exception {
//		multiples = new Multiples();
//		
//	}
//	
//	@Test
//	public void testMultiples() {
//		Integer expectedValue = 999;
//		Integer firstInputValue = 3;
//		Integer secondInputValue = 9;
//		
////		Integer lowerBound = 0;
////		Integer upperBound = 1000;
//		
//		assertEquals(expectedValue, multiples.greatestMultipleInRange(firstInputValue, secondInputValue));
//	}
//
//}
//
