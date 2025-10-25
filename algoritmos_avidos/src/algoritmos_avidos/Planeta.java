package algoritmos_avidos;

public class Planeta {
	private int indice;
	private int distancia;
	private int precioPorLitro;

	public Planeta(int indice, int distancia, int precioPorLitro) {
		this.indice = indice;
		this.distancia = distancia;
		this.precioPorLitro = precioPorLitro;
	}

	public int getIndice() {
		return indice;
	}

	public int getDistancia() {
		return distancia;
	}

	public int getPrecioPorLitro() {
		return precioPorLitro;
	}
}
