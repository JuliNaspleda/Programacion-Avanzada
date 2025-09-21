package Tareas;

public class Guerrero {
	private String nombre;
	private int fuerza;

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

	public Guerrero lucharCon(Guerrero otro) {
		Guerrero vencedor;
		if (this.fuerza > otro.fuerza) {
			this.fuerza -= otro.fuerza;
			otro.fuerza = 0;
			vencedor = this;
		} else if (this.fuerza < otro.fuerza) {
			otro.fuerza -= this.fuerza;
			this.fuerza = 0;
			vencedor = otro;
		} else {
			this.fuerza = 0;
			otro.fuerza = 0;
			vencedor = null;
		}
		return vencedor;
	}

}
