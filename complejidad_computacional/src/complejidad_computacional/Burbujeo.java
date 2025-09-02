package complejidad_computacional;

public class Burbujeo {
	public static <T extends Comparable<T>> void ordenar(T[] array) {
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
}
