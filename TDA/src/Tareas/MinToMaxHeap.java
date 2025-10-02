package Tareas;

public class MinToMaxHeap {

	public static void convertir(int[] array) {
		int n = array.length - 1;

		for (int i = n / 2; i >= 1; i--) {
			ubicar(array, n, i);
		}

	}

	private static void ubicar(int[] array, int n, int i) {
		int max = i;
		int hIzq = 2 * i;
		int hDer = 2 * i + 1;

		if (hIzq <= n && array[hIzq] > array[max]) {
			max = hIzq;
		}

		if (hDer <= n && array[hDer] > array[max]) {
			max = hDer;
		}

		if (max != i) {
			int aux = array[i];
			array[i] = array[max];
			array[max] = aux;
			ubicar(array, n, max);
		}
	}
}
