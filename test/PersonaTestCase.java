import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.Date;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ar.edu.unq.po2.tp3.Persona;

class PersonaTestCase {
	Persona pepe;
	Persona pipi;
	LocalDate fechaNacimientoPepe;
	LocalDate fechaNacimientoPipi;
	
	@BeforeEach
	public void setUp() {
		fechaNacimientoPepe = LocalDate.of(1994,07,05);
		fechaNacimientoPipi = LocalDate.of(1995,07,05);
		
		pepe = new Persona("Pepe", fechaNacimientoPepe );
		pipi = new Persona("Pepe", fechaNacimientoPipi );
	}

	@Test
	void testCompararEdades() {
		assertEquals(true, pepe.menorQue(pipi));;
	}
	
	@Test
	void testEdadDePepe() {
		assertEquals(31, pepe.edad());
	}

}
