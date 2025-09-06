package complejidad_computacional;

public class Busqueda {
	
	public static <T extends Comparable<T>> int binaria(T[] array, T bus) {
		int inicio = 0;
		int fin = array.length - 1;

		while (inicio <= fin) {
			int medio = inicio + (fin - inicio) / 2;

			if (bus.equals(array[medio]))
				return medio;
			if (bus.compareTo(array[medio]) < 0)
				fin = medio - 1;
			else
				inicio = medio + 1;
		}

		return -1;
	}
}
