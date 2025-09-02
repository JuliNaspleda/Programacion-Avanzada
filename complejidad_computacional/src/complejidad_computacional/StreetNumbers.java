package complejidad_computacional;

public class StreetNumbers {

	public int constante(int n) {
		if (n < 8)
			return -1;

		double nroCasa = Math.sqrt((long) n * (n + 1) / 2);
		if (nroCasa == Math.floor(nroCasa))
			return (int) nroCasa;

		return -1;
	}

	public int lineal(int n) {

		long sumatoriaIzquierda = 0;
		long sumatoriaDerecha = n;

		for (int i = 1; i < n - 1; i++)
			sumatoriaIzquierda += i;

		for (int i = n - 1; i > 1 && sumatoriaIzquierda >= sumatoriaDerecha; i--) {
			if (sumatoriaIzquierda == sumatoriaDerecha)
				return i;
			sumatoriaIzquierda -= (i - 1);
			sumatoriaDerecha += i;
		}

		return -1;
	}

	public int cuadratica(int n) {

		for (int i = n - 1; i > 1; i--) {
			long sumatoriaIzquierda = 0;
			long sumatoriaDerecha = 0;

			for (int j = i - 1; j > 0; j--)
				sumatoriaIzquierda += j;

			for (int j = i + 1; j <= n; j++)
				sumatoriaDerecha += j;

			if (sumatoriaIzquierda == sumatoriaDerecha)
				return i;
		}

		return -1;
	}
}
