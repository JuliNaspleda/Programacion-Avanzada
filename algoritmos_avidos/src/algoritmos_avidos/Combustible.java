package algoritmos_avidos;

public class Combustible {
	private static final int capTanque = 400;
	private static final int[] paradas = { 200, 375, 550, 750 };

	public static int minimasParadasA(int destino) {
		int pos = 0;
		int tanque = capTanque;
		int cantParadas = 0;
		int i = 0;

		while (pos != destino) {
			int distProx;
			if (i < paradas.length && paradas[i] < destino) {
				distProx = paradas[i] - pos;
			} else {
				distProx = destino - pos;
			}
			if (tanque >= distProx) {
				tanque -= distProx;
			} else {
				tanque = capTanque - distProx;
				cantParadas++;
			}
			pos += distProx;
			i++;
		}
		return cantParadas;
	}

}