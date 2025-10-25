package grafos;

public class GrafoMatAd {
	private String[] nombresNodos;
	private double[][] matrizAdyacencia; // FILA ES EL ORIGEN, COLUMNA ES EL DESTINO
	private int[] predecesores; // Agregar como atributo de la clase
	private int cantNodos;

	public GrafoMatAd(int cantidadNodos, String[] nombresNodos) {
		this.cantNodos = cantidadNodos;
		this.nombresNodos = new String[cantNodos];
		System.arraycopy(nombresNodos, 0, this.nombresNodos, 0, cantNodos);

		this.matrizAdyacencia = new double[cantNodos][cantNodos];

		// Inicializar la matriz con el valor por defecto (Double.MAX_VALUE)
		for (int i = 0; i < cantNodos; i++) {
			for (int j = 0; j < cantNodos; j++) {
				this.matrizAdyacencia[i][j] = Double.MAX_VALUE;
			}
		}
	}

	private int indiceDe(String nodo) {
		for (int i = 0; i < this.cantNodos; i++) {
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

		matrizAdyacencia[origInd][destInd] = peso;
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

		return matrizAdyacencia[origInd][destInd];
	}

	public double[] dijkstra(String origen) {
		int origenIdx = indiceDe(origen);
		if (origenIdx == -1) {
			throw new IllegalArgumentException("Nodo origen inexistente");
		}
		int n = this.cantNodos;

		double[] dist = new double[n];
		boolean[] visitado = new boolean[n];
		this.predecesores = new int[n];

		// Inicialización
		for (int i = 0; i < n; i++) {
			dist[i] = Double.MAX_VALUE;
			this.predecesores[i] = -1;
		}

		dist[origenIdx] = 0.0;

		// Algoritmo de Dijkstra
		for (int count = 0; count < n - 1; count++) {
			// 1. Seleccionar el nodo no visitado con menor distancia
			double minDist = Double.MAX_VALUE;
			int w = -1;
			for (int i = 0; i < n; i++) {
				if (!visitado[i] && dist[i] < minDist) {
					minDist = dist[i];
					w = i;
				}
			}

			if (w == -1)
				break; // No quedan alcanzables

			// 2. Marcar como visitado
			visitado[w] = true;

			// 3. Actualizar distancias a los vecinos
			for (int v = 0; v < n; v++) {
				double peso = matrizAdyacencia[w][v];
				if (!visitado[v] && peso != Double.MAX_VALUE && dist[w] + peso < dist[v]) {
					dist[v] = dist[w] + peso;
					this.predecesores[v] = w;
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
		StringBuilder sb = new StringBuilder();

		// 1. Calcular el ancho máximo necesario
		int anchoMax = 0;

		// El ancho debe cubrir todos los nombres de nodos
		for (String nombre : nombresNodos) {
			if (nombre.length() > anchoMax) {
				anchoMax = nombre.length();
			}
		}

		// También verificar el ancho de los valores de la matriz
		for (int i = 0; i < cantNodos; i++) {
			for (int j = 0; j < cantNodos; j++) {
				// Convertir a String solo si NO es el valor máximo
				if (matrizAdyacencia[i][j] != Double.MAX_VALUE) {
					String valor = String.valueOf(matrizAdyacencia[i][j]);
					if (valor.length() > anchoMax) {
						anchoMax = valor.length();
					}
				}
			}
		}

		// El guión ("-") debe caber
		if (1 > anchoMax) {
			anchoMax = 1;
		}

		// Dejar al menos 2 espacios de margen
		anchoMax += 2;

		// 2. Encabezado (nombres de columnas)
		sb.append(" ".repeat(anchoMax)); // espacio para la primera columna (fila de nombres)
		for (int j = 0; j < cantNodos; j++) {
			sb.append(String.format("%" + anchoMax + "s", nombresNodos[j]));
		}
		sb.append("\n");

		// 3. Filas
		for (int i = 0; i < cantNodos; i++) {
			// Nombre de la fila
			sb.append(String.format("%" + anchoMax + "s", nombresNodos[i]));
			// Pesos de la fila
			for (int j = 0; j < cantNodos; j++) {
				double peso = matrizAdyacencia[i][j];
				// Comparamos el double con Double.MAX_VALUE
				String celda = (peso == Double.MAX_VALUE) ? "-" : String.valueOf(peso);
				sb.append(String.format("%" + anchoMax + "s", celda));
			}
			sb.append("\n");
		}

		return sb.toString();
	}

}