package TDA;

import java.util.ArrayList;
import java.util.List;

public class Monticulo {
	private List<Nodo> array;
	private int cantElem;

	public Monticulo() {
		this.array = new ArrayList<>();
		this.cantElem = 0;
	}

	public <T extends Comparable<T>> void poner(T elemento, int prioridad) {
		this.cantElem++;
		Nodo nodo = new Nodo(elemento, prioridad, this.cantElem);
		this.array.add(nodo);

		int posPadre = this.cantElem / 2;
		Nodo padre = this.array.get(posPadre);

		while (nodo.compareTo(padre) < 0) {
			Nodo aux = padre;
			this.array.set(posPadre, nodo);
			this.array.set(this.cantElem, aux);

			posPadre = posPadre / 2;
			padre = this.array.get(posPadre);
		}
	}

	public <T extends Comparable<T>> T sacar() {
		if (this.cantElem == 0) {
			return null;
		}
		T resultado = (T) this.array.get(1).elemento;

		Nodo nodo = this.array.getLast();
		this.array.set(1, nodo);
		int posPadre = 1;
		int posHijoIzq = posPadre * 2;
		int posHijoDer = posPadre * 2 + 1;
		Nodo hijoIzq = this.array.get(posHijoIzq);
		Nodo hijoDer = this.array.get(posHijoDer);
		Nodo hijoMenor;
		int posHijoMenor;
		if (hijoIzq.compareTo(hijoDer) < 0) {
			hijoMenor = hijoIzq;
			posHijoMenor = posHijoIzq;
		} else {
			hijoMenor = hijoDer;
			posHijoMenor = posHijoDer;
		}
		while (hijoMenor.compareTo(nodo) < 0) {
			Nodo aux = nodo;
			this.array.set(1, hijoMenor);
			this.array.set(this.cantElem, aux);
			posPadre = posHijoMenor;
			posHijoIzq = posPadre * 2;
			posHijoDer = posPadre * 2 + 1;
			hijoIzq = this.array.get(posHijoIzq);
			hijoDer = this.array.get(posHijoDer);
			if (hijoIzq.compareTo(hijoDer) < 0) {
				hijoMenor = hijoIzq;
				posHijoMenor = posHijoIzq;
			} else {
				hijoMenor = hijoDer;
				posHijoMenor = posHijoDer;
			}
		}

		this.cantElem--;
		return resultado;
	}

	private class Nodo<T extends Comparable<T>> implements Comparable<Nodo<T>> {
		private T elemento;
		private int prioridad;
		private int orden;

		public Nodo(T elemento, int prioridad, int orden) {
			this.elemento = elemento;
			this.prioridad = prioridad;
			this.orden = orden;
		}

		@Override
		public int compareTo(Nodo<T> o) {
			if (this.prioridad < o.prioridad) {
				return -1;
			}
			if (this.prioridad > o.prioridad) {
				return 1;
			}
			if (this.orden < o.orden) {
				return -1;
			}

			return 1;
		}

	}
}
