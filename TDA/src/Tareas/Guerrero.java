package Tareas;

public class Guerrero {
	private String nombre;
	private int fuerza;
	private String equipo;

	public Guerrero(String nombre, int fuerza, String equipo) {
		this.nombre = nombre;
		this.fuerza = fuerza;
		this.equipo = equipo;
	}
	
	public Guerrero(String nombre, int fuerza) {
		this.nombre = nombre;
		this.fuerza = fuerza;
	}

	@Override
	public String toString() {
		return nombre + " (" + fuerza + ")";
	}

	public String getNombre() {
		return nombre;
	}

	public int getFuerza() {
		return fuerza;
	}

	public ResultadoCombate lucharCon(Guerrero otro) {
		ResultadoCombate resultado;
		if (this.equipo != null && this.equipo.equals(otro.equipo)) {
			resultado = ResultadoCombate.MISMO_EQUIPO;
		} else if (this.fuerza > otro.fuerza) {
			this.fuerza -= otro.fuerza;
			otro.fuerza = 0;
			resultado = ResultadoCombate.GANO;
		} else if (this.fuerza < otro.fuerza) {
			otro.fuerza -= this.fuerza;
			this.fuerza = 0;
			resultado = ResultadoCombate.MURIO;
		} else {
			this.fuerza = 0;
			otro.fuerza = 0;
			resultado = ResultadoCombate.MURIERON_AMBOS;
		}
		return resultado;
	}

}
