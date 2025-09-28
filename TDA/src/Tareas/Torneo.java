package Tareas;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import TDA.MonticuloMaximo;

/**
 * Consigna Parte 1: El torneo
 * 
 * En el imponente Coliseo de Hierro, los guerreros más temidos del reino se
 * reúnen para un torneo sin piedad. De este sangriento enfrentamiento surgirá
 * el título de Campeón Eterno, o la arena quedará sembrada de cadáveres si
 * ninguno sobrevive.
 * 
 * Reglas del Coliseo Siempre se eligen a los dos guerreros con mayor fuerza
 * para combatir. Tras el choque de espadas, el más fuerte vence, pero queda
 * debilitado, conservando solo la diferencia de fuerzas con respecto a su
 * rival. Si ambos poseen la misma fuerza, mueren en el acto, dejando la arena
 * manchada de sangre. El torneo continúa hasta que sólo quede un guerrero en
 * pie… o ninguno.
 * 
 * Ejemplo de Torneo
 * 
 * Guerreros iniciales: Ragnar (7) Kael (4) Darius (9) Ordan (3)
 * 
 * Desarrollo del torneo: Darius (9) vs Ragnar (7) → Gana Darius, pero queda con
 * fuerza 2. Ordan (3) vs Kael (4) → Gana Kael, pero queda con fuerza 1. Kael
 * (1) vs Darius (2) → Gana Darius, pero queda con fuerza 1.
 * 
 * Resultado final: El Guerrero Campeón es Darius, con fuerza 1.
 * 
 * Parte 2: Torneo por Equipos Ahora los torneos quieren jugarse con equipos,
 * por lo que dos personas del mismo equipo no pueden pelear entre sí por más
 * que sean los dos más fuertes del coliseo. Los combates, de todos modos,
 * siguen siendo de un luchador contra otro luchador, pero si los dos más
 * fuertes pertenecen al mismo equipo, no lucharán entre sí. El torneo continúa
 * hasta que sólo quede un equipo en pie, con uno o más gladiadores
 */
public class Torneo {
	private List<Guerrero> participantes;

	public Torneo() {
		this.participantes = new ArrayList<Guerrero>();
	}

	public void agregarParticipante(Guerrero g) {
		this.participantes.add(g);
	}

	public void eliminarTodosParticipantes() {
		this.participantes.clear();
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
			ResultadoCombate resultado = g1.lucharCon(g2);
			if (resultado == ResultadoCombate.GANO) {
				mont.poner(g1, g1.getFuerza());
			}
			g1 = mont.sacar();
			g2 = mont.sacar();
		}

		return g1 == null ? g2 : g1;
	}

	public List<Guerrero> jugarPorEquipos() {
		if (this.participantes.size() == 0) {
			return null;
		}
		List<Guerrero> masFuertes = new LinkedList<>();
		if (this.participantes.size() == 1) {
			masFuertes.add(this.participantes.get(0));
			return masFuertes;
		}

		MonticuloMaximo<Guerrero> mont = new MonticuloMaximo<>();
		for (Guerrero g : participantes) {
			mont.poner(g, g.getFuerza());
		}

		MonticuloMaximo<Guerrero> montMasFuertes = new MonticuloMaximo<>();

		Guerrero g1 = mont.sacar();
		Guerrero g2 = mont.sacar();

		while (g1 != null && g2 != null) {
			ResultadoCombate resultado = g1.lucharCon(g2);

			if (resultado == ResultadoCombate.MISMO_EQUIPO) {
				montMasFuertes.poner(g2, g2.getFuerza());
				g2 = mont.sacar();
			} else {
				if (resultado == ResultadoCombate.GANO) {
					Guerrero masFuerte = montMasFuertes.verMaximo();
					if(masFuerte != null && g1.getFuerza() > masFuerte.getFuerza()) {
						montMasFuertes.poner(g1, g1.getFuerza());						
					} else {
						mont.poner(g1, g1.getFuerza());
					}
				}
				if ((g1 = montMasFuertes.sacar()) == null) {
					g1 = mont.sacar();
				}
				g2 = mont.sacar();
			}
		}
		if (g1 != null) {
			montMasFuertes.poner(g1, g1.getFuerza());
		}

		Guerrero g;
		while ((g = montMasFuertes.sacar()) != null) {
			masFuertes.add(g);
		}

		return masFuertes;
	}
}