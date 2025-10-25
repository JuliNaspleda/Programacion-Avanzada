package algoritmos_avidos;

public class MisionEspacial {
	private Planeta[] planetas;
	private int capacidadMax;

	public MisionEspacial(Planeta[] planetas, int capacidadMax) {
		this.planetas = planetas;
		this.capacidadMax = capacidadMax;
	}

	public int obtenerCostoMinimoA(int destino) {
		int costo = 0;
		int capacidad = 0;
		Planeta planetaActual = this.planetas[0];
		int pos = planetaActual.getDistancia();

		while (pos + capacidad < destino) {
			// buscamos cual es la distancia al planeta mas barato al que se pueda llegar
			Planeta planetaMasBarato = planetaActual;
			for (int j = planetaActual.getIndice(); j < planetas.length && planetas[j].getDistancia() < destino
					&& (planetas[j].getDistancia() - pos) < capacidadMax; j++) {
				Planeta planeta = this.planetas[j];
				if (planeta.getPrecioPorLitro() < planetaMasBarato.getPrecioPorLitro()) {
					planetaMasBarato = planeta;
				}
			}
			// si el mas barato es el actual
			if (planetaMasBarato.getDistancia() == pos) {
				// si puedo llegar a destino, cargo lo necesario para llegar y voy
				if (destino - pos <= capacidadMax) {
					costo += planetaActual.getPrecioPorLitro() * (destino - pos - capacidad);
					pos = destino;
				} else {
					// sino cargo hasta llenar el tanque y voy al siguiente planeta
					costo += planetaActual.getPrecioPorLitro() * (capacidadMax - capacidad);
					planetaActual = this.planetas[planetaMasBarato.getIndice() + 1];
					capacidad = capacidadMax - (planetaActual.getDistancia() - pos);
					pos = planetaActual.getDistancia();
				}
			} else {
				// sino cargo en el actual lo necesario para llegar al siguiente que sea mas
				// barato que donde estoy ahora
				int distAMasBarato = planetaMasBarato.getDistancia() - pos;
				if (capacidad >= distAMasBarato) {
					capacidad -= distAMasBarato;
				} else {
					costo += (planetaMasBarato.getDistancia() - pos - capacidad) * planetaActual.getPrecioPorLitro();
				}
				planetaActual = planetaMasBarato;
				pos = planetaMasBarato.getDistancia();
				capacidad = 0;
			}
		}
		return costo;
	}
}
