package grafos;

public class Nodo<T> {
	private int id;
	private T peso;

	public Nodo(int id, T peso) {
		this.id = id;
		this.peso = peso;
	}

	public T getPeso() {
		return this.peso;
	}

	public int getId() {
		return this.id;
	}

}