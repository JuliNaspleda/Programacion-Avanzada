package algoritmos_avidos;

import java.util.LinkedHashMap;
import java.util.Map;

public class CambioMoneda {
	private static final int[] denominaciones = { 10000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1 };

	public static Map<Integer, Integer> cambiar(int monto) {
		Map<Integer, Integer> mapRet = new LinkedHashMap<>();

		for (int i = 0; i < denominaciones.length; i++) {
			int denominacion = denominaciones[i];
			int cant = monto / denominacion;
			if (cant > 0) {
				monto %= denominacion;
				mapRet.put(denominacion, cant);
			}
		}

		return mapRet;
	}
}
