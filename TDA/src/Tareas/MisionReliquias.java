package Tareas;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;

import TDA.MonticuloMaximo;
import TDA.MonticuloMinimo;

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
