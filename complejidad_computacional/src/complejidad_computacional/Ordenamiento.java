package complejidad_computacional;

public class Ordenamiento {

	public static <T extends Comparable<T>> void burbujeo(T[] array) {
		boolean huboIntercambio = true;

		for (int i = 0; i < array.length - 1 && huboIntercambio; i++) {
			huboIntercambio = false;
			for (int j = 0; j < array.length - 1 - i; j++) {
				if (array[j].compareTo(array[j + 1]) > 0) {
					T aux = array[j];
					array[j] = array[j + 1];
					array[j + 1] = aux;
					huboIntercambio = true;
				}
			}
		}
	}

	public static <T extends Comparable<T>> void insercion(T[] array) {
		for (int i = 1; i < array.length; i++) {
			int indiceOrdenado = i - 1;
			T elemActual = array[i];

			while (indiceOrdenado >= 0 && elemActual.compareTo(array[indiceOrdenado]) < 0) {
				array[indiceOrdenado + 1] = array[indiceOrdenado];
				indiceOrdenado--;
			}
			array[indiceOrdenado + 1] = elemActual;
		}
	}

	public static <T extends Comparable<T>> void insercionConCentinela(T[] array) {
		// busco el indice del minimo
		int indiceMin = 0;
		for (int i = 1; i < array.length; i++) {
			if (array[i].compareTo(array[indiceMin]) < 0)
				indiceMin = i;
		}
		// lo pongo primero para evitar preguntar por el desborde luego
		T aux = array[0];
		array[0] = array[indiceMin];
		array[indiceMin] = aux;

		for (int i = 2; i < array.length; i++) {
			int indiceOrdenado = i - 1;
			T elemActual = array[i];

			while (elemActual.compareTo(array[indiceOrdenado]) < 0) {
				array[indiceOrdenado + 1] = array[indiceOrdenado];
				indiceOrdenado--;
			}
			array[indiceOrdenado + 1] = elemActual;
		}
	}

	public static <T extends Comparable<T>> void seleccion(T[] array) {
		for (int i = 0; i < array.length - 1; i++) {
			int indiceMin = i;
			for (int j = i + 1; j < array.length; j++) {
				if (array[j].compareTo(array[indiceMin]) < 0)
					indiceMin = j;
			}
			T aux = array[i];
			array[i] = array[indiceMin];
			array[indiceMin] = aux;
		}
	}
}
