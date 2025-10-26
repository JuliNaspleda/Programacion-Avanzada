package algoritmos_avidos;

public class Main {
	public static void main(String[] args) {
		System.out.println(CambioMoneda.cambiar(35323).toString());

		System.out.println(Combustible.minimasParadasA(950));

		Planeta[] planetas = { new Planeta(0, 0, 4), new Planeta(1, 2, 5), new Planeta(2, 8, 2), new Planeta(3, 12, 6),
				new Planeta(4, 20, 3) };

		MisionEspacial mision = new MisionEspacial(planetas, 10);
		System.out.println(mision.obtenerCostoMinimoA(25));

		Cañon[] cañones = { new Cañon(1, 2, 3),
							new Cañon(2, 7, 5),
							new Cañon(3, 14, 4),
							new Cañon(4, 17, 6),
							new Cañon(5, 20, 2),
							new Cañon(6, 5, 1) };
		
		MuroRose muro = new MuroRose(cañones);
		System.out.println(muro.defender(0, 20));
	}
}
