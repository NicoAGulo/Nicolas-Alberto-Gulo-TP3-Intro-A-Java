import java.util.List;


import ar.edu.unq.po2.tp3.Persona;

public class EquipoDeTrabajo {
	String nombre;
	List<Persona> integrantes;

	public EquipoDeTrabajo(String _nombre, List<Persona> _integrantes) {
		this.nombre = _nombre;
		this.integrantes = _integrantes;
	}

	public String getNombre() {
		return nombre;
	}

	public Integer promedioEdadIntegrantes() {
		return (int) integrantes	.stream()
							.mapToInt(Persona::edad)
							.average()
							.orElse(0);
	}

	
	

}
