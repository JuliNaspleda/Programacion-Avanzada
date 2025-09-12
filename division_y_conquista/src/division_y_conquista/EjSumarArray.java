package division_y_conquista;

public class EjSumarArray {

	public static int sumarElementosIterativa(int[] array) {
		int sum = 0;
		for (int i = 0; i < array.length; i++) {
			sum += array[i];
		}
		return sum;
	}

	public static int sumarElementosRec(int[] array) {
		if (array.length == 0) {
			return 0;
		}
		return sumarRec(array, 0);
	}

	private static int sumarRec(int[] array, int limInf) {
		if (limInf == array.length - 1) {
			return array[limInf];
		}

		return array[limInf] + sumarRec(array, limInf + 1);
	}

	public static int sumarElementosDivYConq(int[] array) {
		if (array.length == 0) {
			return 0;
		}
		
		return sumarDivRec(array, 0, array.length - 1);
	}
	
	private static int sumarDivRec(int[] array, int izq, int der) {
		if (der == izq) {
			return array[izq];
		}
		int medio = izq + (der - izq) / 2;
		return sumarDivRec(array, izq, medio) + sumarDivRec(array, medio + 1, der);
	}
}
