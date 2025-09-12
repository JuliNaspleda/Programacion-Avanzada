package division_y_conquista;

public class EjPotencia {
	public static int pow(int base, int exponente) {
		if (exponente == 0) {
			return 1;
		}
		if (exponente == 1) {
			return base;
		}
		int mediaPotencia = pow(base, exponente / 2);

		return exponente % 2 == 0 ? mediaPotencia * mediaPotencia : base * mediaPotencia * mediaPotencia;
	}
}
