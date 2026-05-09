package ar.edu.unq.po2.tp3;

import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.Date;

public class Persona {
	private String nombre;
	private String apellido;
	private LocalDate fechaNacimiento;
	
	//Constructor especifico para Punto 10
	public Persona(String _nombre, LocalDate _fechaNacimiento) {
		this.nombre = _nombre;
		this.fechaNacimiento = _fechaNacimiento;
	}
	
	//Constructor especifico para Punto 11
	public Persona(String _nombre, String _apellido, LocalDate _fechaNacimiento) {
		this.nombre = _nombre;
		this.apellido= _apellido;
		//Date to LocalDate
		this.fechaNacimiento = _fechaNacimiento;
	}
	
	public Integer edad() {
		LocalDate fechaActual= LocalDate.now();
		Period periodo = Period.between(fechaNacimiento, fechaActual);
		
		return periodo.getYears();
	}
	
	public Boolean menorQue(Persona _persona) {
		return this.edad()>_persona.edad();
	}
	
	
	
	
	
	
	
}
