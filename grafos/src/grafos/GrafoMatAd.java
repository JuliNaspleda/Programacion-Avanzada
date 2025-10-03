package grafos;

public class GrafoMatAd<T> {
	private String[] nombresNodos;
	private T[][] matrizAdyacencia; // FILA ES EL ORIGEN, COLUMNA ES EL DESTINO
	private int cantNodos;
	private T valorNodosNoConexosDefault;

	@SuppressWarnings("unchecked")
	public GrafoMatAd(int cantidadNodos, String[] nombresNodos, T valorNodosNoConexosDefault) {
		this.cantNodos = cantidadNodos;
		this.nombresNodos = new String[cantNodos];
		this.valorNodosNoConexosDefault = valorNodosNoConexosDefault;
		System.arraycopy(nombresNodos, 0, this.nombresNodos, 0, cantNodos);

		this.matrizAdyacencia = (T[][]) new Object[cantNodos][cantNodos];

		// Inicializar la matriz con el valor por defecto
		for (int i = 0; i < cantNodos; i++) {
			for (int j = 0; j < cantNodos; j++) {
				this.matrizAdyacencia[i][j] = valorNodosNoConexosDefault;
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

	public void agregarArista(String origen, String destino, T peso) {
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

	public T obtenerPeso(String origen, String destino) {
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
				String valor = String.valueOf(matrizAdyacencia[i][j]);
				if (valor.length() > anchoMax) {
					anchoMax = valor.length();
				}
			}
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
				T peso = matrizAdyacencia[i][j];
				String celda = (peso == null || peso.equals(this.valorNodosNoConexosDefault)) ? "-" : peso.toString();
				sb.append(String.format("%" + anchoMax + "s", celda));
			}
			sb.append("\n");
		}

		return sb.toString();
	}

}
