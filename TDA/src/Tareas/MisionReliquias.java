package Tareas;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;

//import TDA.MonticuloMaximo;
//import TDA.MonticuloMinimo;


/**
 * Consigna
En los días antiguos, cuando los dragones dominaban los cielos y los magos dictaban el destino de los reinos, existían dos cofres mágicos que guardaban gemas imbuidas de un poder ancestral:

El Cofre de los Guardianes (g[]), protector de las tradiciones y la sabiduría antigua.
El Cofre de los Conquistadores (c[]), fuente de ambición, gloria y dominio.

Cada gema brilla con un color único que refleja la magnitud de su poder.

La Tarea Sagrada
El Consejo de Sabios te encomienda un destino ineludible:

“Forja el Gran Tesoro Único: una colección de exactamente n gemas distintas, las más poderosas de entre ambos cofres.”

Pero las piedras sagradas imponen sus reglas eternas:

Las gemas del Cofre de los Conquistadores (c[]) tienen prioridad absoluta: Si un mismo poder aparece en ambos cofres, prevalece siempre la gema conquistadora.
El orden de aparición de las gemas en sus cofres es inviolable.
El Gran Tesoro debe contener las n gemas más poderosas y únicas entre ambos cofres.

Ejemplo de Aventura

Los cofres revelan sus tesoros:

Cofre de los Guardianes (g[]) = [2, 5, 4, 7]
2 → Gema de Zafiro Neblina
5 → Gema de Esmeralda Antigua
4 → Gema de Topacio Áureo
7 → Gema de Amatista Celestial

Cofre de los Conquistadores (c[]) = [7, 3, 5, 6]
7 → Gema de Diamante Radiante
3 → Gema de Jade Profundo
5 → Gema de Rubí Carmesí
6 → Gema de Ópalo de Fuego

El Gran Tesoro Único debe contener las 4 gemas más poderosas y únicas de ambos cofres, respetando las prioridades:

Del Cofre de los Conquistadores: Diamante Radiante (7), Rubí Carmesí (5), Ópalo de Fuego (6)
Del Cofre de los Guardianes: Topacio Áureo (4)

Resultado final: [Diamante Radiante, Rubí Carmesí, Ópalo de Fuego, Topacio Áureo]
(en ese orden)
 */
public class MisionReliquias {
	private List<Gema> cofreGuardianes;
	private List<Gema> cofreConquistadores;

	public MisionReliquias() {
		this.cofreGuardianes = new ArrayList<>();
		this.cofreConquistadores = new ArrayList<>();
	}

	public void agregarGemaGuardianes(Gema gema) {
		this.cofreGuardianes.add(gema);
	}

	public void agregarGemaConquistadores(Gema gema) {
		this.cofreConquistadores.add(gema);
	}
/*
	public List<Gema> obtenerGranTesoro(int cantGemas) {
		if (cantGemas > (this.cofreGuardianes.size() + this.cofreConquistadores.size())) {
			return null;
		}
		List<Gema> granTesoro = new ArrayList<>();

		MonticuloMaximo<Integer> montConq = new MonticuloMaximo<>();
		MonticuloMaximo<Integer> montGuard = new MonticuloMaximo<>();

		for (int i = 0; i < cofreConquistadores.size(); i++) {
			montConq.poner(i, cofreConquistadores.get(i).getPoder());
		}

		for (int i = 0; i < cofreGuardianes.size(); i++) {
			montGuard.poner(i, cofreGuardianes.get(i).getPoder());
		}

		Integer posGemaConq = montConq.sacar();
		Integer posGemaGuard = montGuard.sacar();
		Gema gemaConq = null;
		Gema gemaGuard = null;

		MonticuloMinimo<Gema> montConqRes = new MonticuloMinimo<>();
		MonticuloMinimo<Gema> montGuardRes = new MonticuloMinimo<>();

		while (cantGemas > 0 && posGemaConq != null && posGemaGuard != null) {
			gemaConq = this.cofreConquistadores.get(posGemaConq);
			gemaGuard = this.cofreGuardianes.get(posGemaGuard);
			if (gemaConq.compareTo(gemaGuard) > 0) {
				montConqRes.poner(gemaConq, posGemaConq);
				posGemaConq = montConq.sacar();
			} else if (gemaConq.compareTo(gemaGuard) < 0) {
				montGuardRes.poner(gemaGuard, posGemaGuard);
				posGemaGuard = montGuard.sacar();
			} else {
				montConqRes.poner(gemaConq, posGemaConq);
				posGemaConq = montConq.sacar();
				posGemaGuard = montGuard.sacar();
			}
			cantGemas--;
		}

		if (cantGemas > 0) {
			if (posGemaGuard == null) {
				while (cantGemas > 0 && posGemaConq != null) {
					gemaConq = this.cofreConquistadores.get(posGemaConq);
					montConqRes.poner(gemaConq, posGemaConq);
					posGemaConq = montConq.sacar();
					cantGemas--;
				}
			} else {
				while (cantGemas > 0 && posGemaGuard != null) {
					gemaGuard = this.cofreGuardianes.get(posGemaGuard);
					montGuardRes.poner(gemaGuard, posGemaGuard);
					posGemaGuard = montGuard.sacar();
					cantGemas--;
				}
			}
		}

		Gema gema = montConqRes.sacar();
		while (gema != null) {
			granTesoro.add(gema);
			gema = montConqRes.sacar();
		}

		gema = montGuardRes.sacar();
		while (gema != null) {
			granTesoro.add(gema);
			gema = montGuardRes.sacar();
		}

		return granTesoro;
	}
	*/
	
	//otra version
	public List<Gema> obtenerGranTesoro(int n) {
	    // Paso 1: eliminar duplicados (guardianes pisados por conquistadores)
	    Set<Integer> poderesConquistadores = new HashSet<>();
	    for (Gema g : cofreConquistadores) {
	        poderesConquistadores.add(g.getPoder());
	    }

	    List<Gema> combinadas = new ArrayList<>();
	    combinadas.addAll(cofreConquistadores);
	    for (Gema g : cofreGuardianes) {
	        if (!poderesConquistadores.contains(g.getPoder())) {
	            combinadas.add(g);
	        }
	    }

	    // Paso 2: min-heap para quedarnos con las n más poderosas
	    PriorityQueue<Gema> heap = new PriorityQueue<>(
	        Comparator.comparingInt(Gema::getPoder) // min-heap por poder
	    );

	    for (Gema g : combinadas) {
	        if (heap.size() < n) {
	            heap.offer(g);
	        } else if (g.getPoder() > heap.peek().getPoder()) {
	            heap.poll();
	            heap.offer(g);
	        }
	    }

	    // Paso 3: reconstruir en orden de aparición
	    Set<Gema> seleccionadas = new HashSet<>(heap);
	    List<Gema> resultado = new ArrayList<>();
	    for (Gema g : combinadas) {
	        if (seleccionadas.contains(g)) {
	            resultado.add(g);
	        }
	    }

	    return resultado;
	}

}
