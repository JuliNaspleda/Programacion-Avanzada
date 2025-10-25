package grafos;

import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;

public class GrafoListAd {
	private List<List<Nodo>> listaAd;
	private String[] nombresNodos;
	private int[] predecesores = null;

	public GrafoListAd(int cantNodos, String[] nombresNodos) {
		this.nombresNodos = nombresNodos;
		this.listaAd = new LinkedList<>();
		for (int i = 0; i < cantNodos; i++) {
			this.listaAd.add(new LinkedList<Nodo>());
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

	public void agregarArista(String origen, String destino, double peso) {
		int origInd = indiceDe(origen);

		if (origInd == -1) {
			throw new IllegalArgumentException("Origen inexistente");
		}

		int destInd = indiceDe(destino);
		if (destInd == -1) {
			throw new IllegalArgumentException("Destino inexistente");
		}

		this.listaAd.get(origInd).add(new Nodo(destInd, peso));
	}

	public double obtenerPeso(String origen, String destino) {
		int origInd = indiceDe(origen);

		if (origInd == -1) {
			throw new IllegalArgumentException("Origen inexistente");
		}

		int destInd = indiceDe(destino);
		if (destInd == -1) {
			throw new IllegalArgumentException("Destino inexistente");
		}

		List<Nodo> adyacentes = this.listaAd.get(origInd);
		for (Nodo nodo : adyacentes) {
			if (nodo.getId() == destInd) {
				return nodo.getPeso();
			}
		}
		return Double.MAX_VALUE;
	}

	public int getCantNodos() {
		return this.listaAd.size();
	}

	public double[] dijkstra(String origen) {
		int origenIdx = indiceDe(origen);
		if (origenIdx == -1) {
			throw new IllegalArgumentException("Nodo origen inexistente");
		}
		int n = getCantNodos();
		double[] dist = new double[n];
		predecesores = new int[n];
		boolean[] visitado = new boolean[n];

		for (int i = 0; i < n; i++) {
			dist[i] = Double.MAX_VALUE;
			predecesores[i] = -1;
		}

		dist[origenIdx] = 0.0;

		// Cola de prioridad: (distancia acumulada, índice del nodo)
		PriorityQueue<Nodo> pq = new PriorityQueue<>((a, b) -> Double.compare(a.getPeso(), b.getPeso()));
		pq.add(new Nodo(origenIdx, 0.0));

		while (!pq.isEmpty()) {
			Nodo actual = pq.poll();
			int u = actual.getId();

			if (visitado[u])
				continue;
			visitado[u] = true;

			for (Nodo vecino : listaAd.get(u)) {
				int v = vecino.getId();
				double peso = vecino.getPeso();

				if (!visitado[v] && dist[u] + peso < dist[v]) {
					dist[v] = dist[u] + peso;
					predecesores[v] = u;
					pq.add(new Nodo(v, dist[v]));
				}
			}
		}

		return dist;
	}

	public int[] getPredecesores() {
		return this.predecesores;
	}

	@Override
	public String toString() {
		String ret = "";
		for (int i = 0; i < this.listaAd.size(); i++) {
			List<Nodo> list = this.listaAd.get(i);
			String nombre = this.nombresNodos[i];
			ret += nombre + ": ";
			for (Nodo nodo : list) {
				String nombreNodo = this.nombresNodos[nodo.getId()];
				ret += "(" + nombreNodo + ", " + nodo.getPeso() + ") ";
			}
			ret += "\n";
		}
		return ret;
	}

}