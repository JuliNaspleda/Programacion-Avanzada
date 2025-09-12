package division_y_conquista;

public class EjMaxYMin {

	public static int obtenerMaximo(int[] array) {
		if (array.length == 0) {
			throw new IllegalArgumentException("Array vacio, no hay maximo.");
		}
		return obtenerMaximoRec(array, 0, array.length - 1);
	}

	private static int obtenerMaximoRec(int[] array, int izq, int der) {
		if (der == izq) {
			return array[izq];
		}
		int medio = izq + (der - izq) / 2;
		int maximoIzq = obtenerMaximoRec(array, izq, medio);
		int maximoDer = obtenerMaximoRec(array, medio + 1, der);

		return maximoIzq > maximoDer ? maximoIzq : maximoDer;
	}

	public static int obtenerMinimo(int[] array) {
		if (array.length == 0) {
			throw new IllegalArgumentException("Array vacio, no hay minimo.");
		}
		return obtenerMinimoRec(array, 0, array.length - 1);
	}

	private static int obtenerMinimoRec(int[] array, int izq, int der) {
		if (der == izq) {
			return array[izq];
		}
		int medio = izq + (der - izq) / 2;
		int maximoIzq = obtenerMinimoRec(array, izq, medio);
		int maximoDer = obtenerMinimoRec(array, medio + 1, der);

		return maximoIzq < maximoDer ? maximoIzq : maximoDer;
	}

}
