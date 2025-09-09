package complejidad_computacional;

public class ContadorNumerosRango {
	public static int contarEnArrayDesordenado(int[] array, int min, int max) {
		if (min > max)
			return 0;

		int contador = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i] >= min && array[i] <= max)
				contador++;
		}

		return contador;
	}

	public static int contarEnArrayDesordenadoRec(int[] array, int min, int max) {
		if (min > max)
			return 0;

		return contarDesordenadoRec(array, min, max, 0);
	}

	private static int contarDesordenadoRec(int[] array, int min, int max, int limInf) {
		if (array.length == limInf)
			return 0;

		if (array[limInf] >= min && array[limInf] <= max)
			return 1 + contarDesordenadoRec(array, min, max, limInf + 1);

		return contarDesordenadoRec(array, min, max, limInf + 1);
	}

	public static int contarEnArrayOrdenado(int[] array, int min, int max) {
		if (min > max || array.length == 0)
			return 0;

		// para el limite inferior, busco ese valor o el mas proximo que sea mayor
		int inf = bsearchNumOproximoSup(array, min);
		if (inf == -1)
			return 0;

		// para el limite superior, busco ese valor o el mas proximo que sea menor
		int sup = bsearchNumOproximoInf(array, max);
		if (sup == -1)
			return 0;

		return sup - inf + 1;
	}

	private static int bsearchNumOproximoSup(int[] array, int bus) {
		int inicio = 0;
		int fin = array.length - 1;
		int pos = -1;

		while (inicio <= fin) {
			int medio = inicio + (fin - inicio) / 2;
			if (bus <= array[medio]) {
				pos = medio;
				fin = medio - 1;
			} else
				inicio = medio + 1;
		}

		return pos;
	}

	private static int bsearchNumOproximoInf(int[] array, int bus) {
		int inicio = 0;
		int fin = array.length - 1;
		int pos = -1;

		while (inicio <= fin) {
			int medio = inicio + (fin - inicio) / 2;

			if (bus >= array[medio]) {
				pos = medio;
				inicio = medio + 1;
			} else
				fin = medio - 1;
		}

		return pos;
	}

	public static int contarEnArrayOrdenadoRec(int[] array, int min, int max) {
		if (min > max || array.length == 0)
			return 0;

		// para el limite inferior, busco ese valor o el mas proximo que sea mayor
		int inf = bsearchNumOproximoSupRec(array, min, 0, array.length - 1);
		if (inf == -1)
			return 0;

		// para el limite superior, busco ese valor o el mas proximo que sea menor
		int sup = bsearchNumOproximoInfRec(array, max, 0, array.length - 1);
		if (sup == -1)
			return 0;

		return sup - inf + 1;
	}

	private static int bsearchNumOproximoSupRec(int[] array, int bus, int inicio, int fin) {
		int pos = -1;
		if (inicio > fin)
			return pos;

		int medio = inicio + (fin - inicio) / 2;

		if (bus <= array[medio]) {
			pos = medio;
			fin = medio - 1;
		} else
			inicio = medio + 1;

		int posRec = bsearchNumOproximoSupRec(array, bus, inicio, fin);
		return posRec != -1 ? posRec : pos;
	}

	private static int bsearchNumOproximoInfRec(int[] array, int bus, int inicio, int fin) {
		int pos = -1;
		if (inicio > fin)
			return pos;

		int medio = inicio + (fin - inicio) / 2;

		if (bus >= array[medio]) {
			pos = medio;
			inicio = medio + 1;
		} else
			fin = medio - 1;

		int posRec = bsearchNumOproximoInfRec(array, bus, inicio, fin);
		return posRec != -1 ? posRec : pos;
	}
}
