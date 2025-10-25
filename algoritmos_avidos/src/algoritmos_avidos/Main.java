package algoritmos_avidos;

public class Main {
	public static void main(String[] args) {
		System.out.println(CambioMoneda.cambiar(35323).toString());

		System.out.println(Combustible.minimasParadasA(950));

		Planeta[] planetas = { new Planeta(0, 0, 4),
							   new Planeta(1, 2, 5), 
							   new Planeta(2, 8, 2), 
							   new Planeta(3, 12, 6),
							   new Planeta(4, 20, 3) };
		
		MisionEspacial mision = new MisionEspacial(planetas, 10);
		System.out.println(mision.obtenerCostoMinimoA(25));
	}
}
