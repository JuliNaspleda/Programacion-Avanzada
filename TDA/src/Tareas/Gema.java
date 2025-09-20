package Tareas;

public class Gema implements Comparable<Gema> {
	private String nombre;
	private int poder;

	public Gema(String nombre, int poder) {
		this.nombre = nombre;
		this.poder = poder;
	}

	public String getNombre() {
		return nombre;
	}

	public int getPoder() {
		return poder;
	}

	@Override
	public String toString() {
		return nombre + " (" + poder + ")";
	}

	@Override
	public int compareTo(Gema o) {
		return Integer.compare(this.poder, o.poder);
	}

}
