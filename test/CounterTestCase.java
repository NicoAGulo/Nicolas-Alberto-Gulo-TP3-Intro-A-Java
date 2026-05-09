import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ar.edu.unq.po2.tp3.Counter;

public class CounterTestCase {
	private Counter counter;

	/**
	 * Crea un escenario de test básico, que consiste en un contador con 10 enteros
	 *
	 * @throws Exception
	 */
	@BeforeEach
	public void setUp() throws Exception {
		// Se crea el contador
		counter = new Counter();
		// Se agregan los numeros. Un solo par y nueve impares
		counter.addNumber(1);
		counter.addNumber(3);
		counter.addNumber(5);
		counter.addNumber(7);
		counter.addNumber(9);
		counter.addNumber(1);
		counter.addNumber(1);
		counter.addNumber(1);
		counter.addNumber(1);
		counter.addNumber(4);
	}

	/**
	 * Verifica la cantidad de impares
	 */
	@Test
	public void testOddNumbers() {
		// Getting the odd occurrences
		int amount = counter.getOddOcurrences();
		// I check the amount is the expected one
		assertEquals(amount, 9);
	}
	
	/**
	 * Verifica la cantidad de pares
	 */
	@Test
	public void testEvenNumbers() {
		// Getting the even occurrences
		int amount = counter.getEvenOcurrences();
		// I check the amount is the expected one
		assertEquals(amount, 1);
	}
	
	/**
	 * Verifica la cantidad de multiplos de un numero
	 */
	@Test
	public void testCountMultiplesOf() {
		
		int number = 1;
		int number2 = 2;
		int number3 = 3;
		
		// Getting occurrences of multiples of the number
		int amount = counter.countMultiplesOf(number);
		int amount2 = counter.countMultiplesOf(number2);
		int amount3 = counter.countMultiplesOf(number3);
		// I check the amount is the expected one
		assertEquals(amount, 10);
		assertEquals(amount2, 1);
		assertEquals(amount3, 2);
		
	}
	
	
}
