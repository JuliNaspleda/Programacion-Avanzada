package grafos;

import java.util.LinkedList;
import java.util.List;

public class GrafoListAd<T> {
	private List<List<Nodo<T>>> listaAd;
	private String[] nombresNodos;

	public GrafoListAd(int cantNodos, String[] nombresNodos) {
		this.nombresNodos = nombresNodos;
		this.listaAd = new LinkedList<>();
		for (int i = 0; i < cantNodos; i++) {
			this.listaAd.add(new LinkedList<Nodo<T>>());
		}
	}

	private int indiceDe(String nodo) {
		for (int i = 0; i < this.nombresNodos.length; i++) {
			if (nombresNodos[i].equals(nodo)) {
				return i;
			}
		}
		return -1;
	}

	public void agregarArista(String origen, String destino, T peso) {
		int origInd = indiceDe(origen);

		if (origInd == -1) {
			throw new IllegalArgumentException("Origen inexistente");
		}

		int destInd = indiceDe(destino);
		if (destInd == -1) {
			throw new IllegalArgumentException("Destino inexistente");
		}

		this.listaAd.get(origInd).add(new Nodo<>(destInd, peso));
	}

	public T obtenerPeso(String origen, String destino) {
		int origInd = indiceDe(origen);

		if (origInd == -1) {
			throw new IllegalArgumentException("Origen inexistente");
		}

		int destInd = indiceDe(destino);
		if (destInd == -1) {
			throw new IllegalArgumentException("Destino inexistente");
		}

		List<Nodo<T>> adyacentes = this.listaAd.get(origInd);
		for (Nodo<T> nodo : adyacentes) {
			if (nodo.getId() == destInd) {
				return nodo.getPeso();
			}
		}
		return null;
	}

	@Override
	public String toString() {
		String ret = "";
		for (int i = 0; i < this.listaAd.size(); i++) {
			List<Nodo<T>> list = this.listaAd.get(i);
			String nombre = this.nombresNodos[i];
			ret += nombre + ": ";
			for (Nodo<T> nodo : list) {
				String nombreNodo = this.nombresNodos[nodo.getId()];
				ret += "(" + nombreNodo + ", " + nodo.getPeso() + ") ";
			}
			ret += "\n";
		}
		return ret;
	}

}
