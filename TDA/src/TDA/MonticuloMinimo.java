package TDA;

import java.util.ArrayList;
import java.util.List;

public class MonticuloMinimo<T> {
	private List<Nodo> array;
	private int cantElem;

	public MonticuloMinimo() {
		this.array = new ArrayList<>();
		this.cantElem = 0;
		this.array.add(null);
	}

	public void poner(T elemento, int prioridad) {
		this.cantElem++;
		Nodo nodo = new Nodo(elemento, prioridad, this.cantElem);
		this.array.add(nodo);

		int posNodo = this.cantElem;
		int posPadre = posNodo / 2;
		Nodo padre;

		while (posPadre != 0 && nodo.compareTo(padre = this.array.get(posPadre)) < 0) {
			this.array.set(posPadre, nodo);
			this.array.set(posNodo, padre);

			posNodo = posPadre;
			posPadre /= 2;
		}
	}

	public T sacar() {
		if (this.cantElem == 0) {
			return null;
		}
		if (this.cantElem == 1) {
			this.cantElem--;
			return this.array.remove(1).elemento;
		}

		T resultado = this.array.get(1).elemento;
		
		Nodo padre = this.array.remove(this.cantElem);
		this.array.set(1, padre);
		this.cantElem--;
		
		Nodo hijoIzq;
		Nodo hijoDer;
		Nodo hijoMenor;
		int posHijoMenor;
		int posPadre = 1;
		int posHijoIzq = posPadre * 2;
		
		if (posHijoIzq > this.cantElem) {
			return resultado;
		}
		
		int posHijoDer = posPadre * 2 + 1;
		
		if (posHijoDer > this.cantElem) {
			hijoMenor = this.array.get(posHijoIzq);
			posHijoMenor = posHijoIzq;
		} else {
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
		
		while (hijoMenor.compareTo(padre) < 0) {
			this.array.set(posPadre, hijoMenor);
			this.array.set(posHijoMenor, padre);
			posPadre = posHijoMenor;
			posHijoIzq = posPadre * 2;
			if (posHijoIzq > this.cantElem) {
				return resultado;
			}
			posHijoDer = posPadre * 2 + 1;
			if (posHijoDer > this.cantElem) {
				hijoMenor = this.array.get(posHijoIzq);
				posHijoMenor = posHijoIzq;
			} else {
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
		}

		return resultado;
	}
	
	public T verMinimo() {
		if(this.cantElem == 0) {
			return null;
		}
		return this.array.get(1).elemento;
	}

	private class Nodo implements Comparable<Nodo> {
		private T elemento;
		private int prioridad;
		private int orden;

		public Nodo(T elemento, int prioridad, int orden) {
			this.elemento = elemento;
			this.prioridad = prioridad;
			this.orden = orden;
		}

		@Override
		public int compareTo(Nodo o) {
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
