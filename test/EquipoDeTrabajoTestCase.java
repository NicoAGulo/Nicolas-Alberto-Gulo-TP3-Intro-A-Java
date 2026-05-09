import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ar.edu.unq.po2.tp3.Persona;

class EquipoDeTrabajoTestCase {
	String nombre;
	List<Persona> integrantes;
	EquipoDeTrabajo equipo;
	Persona persona1;

	Persona persona11;
	
	
	Persona persona2;
	Persona persona3;
	Persona persona4;
	Persona persona5;
	
	
	@BeforeEach
	void setUp() {
		nombre = "Equipo Rocket";
		integrantes = new ArrayList<>();
		
		//Se configuran las personas
		persona1= new Persona("Carlos", LocalDate.of(1994,7,5));
		persona11= new Persona("Carlos", LocalDate.of(1994,7,5));
		persona2= new Persona("Marta", LocalDate.of(1995,6,4));
		persona3= new Persona("Jazmin", LocalDate.of(1993,6,4));
		persona4= new Persona("Pachu", LocalDate.of(1995,8,6));
		persona5= new Persona("Pablo", LocalDate.of(1993,8,6));
		
//		Se agregan las personas a integrantes
		integrantes.add(persona1);
		integrantes.add(persona2);
		integrantes.add(persona3);
		integrantes.add(persona4);
		integrantes.add(persona5);
		
//		Se crea el equipo con su nombre y los integrantes al equipo
		equipo = new EquipoDeTrabajo(nombre, integrantes);
	}
	
	@Test
	void testNombrarEquipo() {
		assertEquals("Equipo Rocket", equipo.getNombre());
	}
	
	@Test
	void testPromedioEdadEquipo() {
		assertEquals(31, equipo.promedioEdadIntegrantes());
	}

}
