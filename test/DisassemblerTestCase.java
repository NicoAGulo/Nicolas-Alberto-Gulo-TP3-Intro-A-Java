import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ar.edu.unq.po2.tp3.Disassembler;

public class DisassemblerTestCase {
	private Disassembler disassembler;
	private ArrayList<Integer> numbers;
	
	/**
	 * Crea un escenario de test básico, que consiste en un buscador del numero con
	 * mas digitos pares en un array de 10 numeros.
	 *
	 * @throws Exception
	 */

	@BeforeEach
	public void setUp() throws Exception {
		
		// Se crea el desamblador
		disassembler = new Disassembler();
		
		// Se instancia donde se alojaran los numeros en cuestion. 
		numbers = new ArrayList<Integer>();
		
		//El numero de mayor digitos pares sera el numero 222222 (6 digitos pares).
		numbers.add(20002);
		numbers.add(222222); //Numero de mayor cantidad de digitos pares
		numbers.add(1111111);
		numbers.add(1);
		numbers.add(4);
		numbers.add(10000);
		numbers.add(1111111111);
		numbers.add(4444);
		numbers.add(99);
		numbers.add(0303456);
	}
	
	@Test
	public void testEvenestOfArray() {
		Integer expectedValue = 222222;
		
		assertEquals(expectedValue, disassembler.mostEven(numbers));
	}

}
