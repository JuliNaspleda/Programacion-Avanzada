package Tareas;

import java.util.ArrayList;
import java.util.List;

import TDA.MonticuloMaximo;

public class Torneo {
	private List<Guerrero> participantes;

	public Torneo() {
		this.participantes = new ArrayList<Guerrero>();
	}

	public void agregarParticipante(Guerrero g) {
		this.participantes.add(g);
	}

	public Guerrero jugar() {
		if (this.participantes.size() == 0) {
			return null;
		}
		if (this.participantes.size() == 1) {
			return this.participantes.get(0);
		}

		MonticuloMaximo<Guerrero> mont = new MonticuloMaximo<>();
		for (Guerrero g : participantes) {
			mont.poner(g, g.getFuerza());
		}

		Guerrero g1 = mont.sacar();
		Guerrero g2 = mont.sacar();

		while (g1 != null && g2 != null) {
			Guerrero vencedor = g1.lucharCon(g2);
			if (vencedor != null) {
				mont.poner(vencedor, vencedor.getFuerza());
			}
			g1 = mont.sacar();
			g2 = mont.sacar();
		}

		return g1 == null ? g2 : g1;
	}
}
