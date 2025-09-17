package complejidad_computacional;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Stack;

public class Ordenamiento {

	public static <T extends Comparable<T>> void burbujeo(T[] array) {
		boolean huboIntercambio = true;

		for (int i = 0; i < array.length - 1 && huboIntercambio; i++) {
			huboIntercambio = false;
			for (int j = 0; j < array.length - 1 - i; j++) {
				if (array[j].compareTo(array[j + 1]) > 0) {
					T aux = array[j];
					array[j] = array[j + 1];
					array[j + 1] = aux;
					huboIntercambio = true;
				}
			}
		}
	}

	public static <T extends Comparable<T>> void insercion(T[] array) {
		for (int i = 1; i < array.length; i++) {
			int indiceOrdenado = i - 1;
			T elemActual = array[i];

			while (indiceOrdenado >= 0 && elemActual.compareTo(array[indiceOrdenado]) < 0) {
				array[indiceOrdenado + 1] = array[indiceOrdenado];
				indiceOrdenado--;
			}
			array[indiceOrdenado + 1] = elemActual;
		}
	}

	public static <T extends Comparable<T>> void insercionConCentinela(T[] array) {
		if (array.length < 2)
			return;
		// busco el indice del minimo
		int indiceMin = 0;
		for (int i = 1; i < array.length; i++) {
			if (array[i].compareTo(array[indiceMin]) < 0)
				indiceMin = i;
		}
		// lo pongo primero para evitar preguntar por el desborde luego
		swap(array, 0, indiceMin);
//		T aux = array[0];
//		array[0] = array[indiceMin];
//		array[indiceMin] = aux;

		for (int i = 2; i < array.length; i++) {
			int indiceOrdenado = i - 1;
			T elemActual = array[i];

			while (elemActual.compareTo(array[indiceOrdenado]) < 0) {
				array[indiceOrdenado + 1] = array[indiceOrdenado];
				indiceOrdenado--;
			}
			array[indiceOrdenado + 1] = elemActual;
		}
	}

	public static <T extends Comparable<T>> void seleccion(T[] array) {
		for (int i = 0; i < array.length - 1; i++) {
			int indiceMin = i;
			for (int j = i + 1; j < array.length; j++) {
				if (array[j].compareTo(array[indiceMin]) < 0)
					indiceMin = j;
			}
			swap(array, i, indiceMin);
		}
	}

	private static <T extends Comparable<T>> void swap(T[] array, int i, int j) {
		T aux = array[i];
		array[i] = array[j];
		array[j] = aux;
	}

	public static <T extends Comparable<T>> void qsort(T[] array) {
		if (array.length < 2)
			return;
		qsortPivotMediana3(array, 0, array.length - 1);
		// qsortPivotMedio(array, 0, array.length - 1);
	}

	private static <T extends Comparable<T>> void qsortPivotMediana3(T[] array, int izq, int der) {
		if (der - izq < 2) {
			if (array[izq].compareTo(array[der]) > 0)
				swap(array, izq, der);
			return;
		}

		int med = izq + (der - izq) / 2;

		// ordeno el primero, el del medio y el ultimo. la mediana de esos tres quedara
		// en la posicion med
		if (array[izq].compareTo(array[med]) > 0)
			swap(array, izq, med);
		if (array[izq].compareTo(array[der]) > 0)
			swap(array, izq, der);
		if (array[med].compareTo(array[der]) > 0)
			swap(array, med, der);

		swap(array, med, der - 1);
		T pivot = array[der - 1];

		int i = izq + 1;
		int j = der - 2;

		while (i <= j) {
			while (i <= j && array[i].compareTo(pivot) < 0)
				i++;
			while (i <= j && array[j].compareTo(pivot) > 0)
				j--;
			if (i <= j) {
				swap(array, i, j);
				i++;
				j--;
			}
		}
		swap(array, i, der - 1);

		qsortPivotMediana3(array, izq, i - 1);
		qsortPivotMediana3(array, i + 1, der);
	}

	public static <T extends Comparable<T>> void qsortPivotMedio(T[] A, int izq, int der) {
		T pivot = A[(izq + der) / 2];
		swap(A, (izq + der) / 2, der);

		int i = izq;
		int j = der - 1;

		while (i <= j) {
			while (i <= j && A[i].compareTo(pivot) < 0)
				i++;
			while (i <= j && A[j].compareTo(pivot) > 0)
				j--;
			if (i <= j) {
				swap(A, i, j);
				i++;
				j--;
			}
		}

		swap(A, der, i);

		if (izq < i - 1)
			qsortPivotMedio(A, izq, i - 1);
		if (i + 1 < der)
			qsortPivotMedio(A, i + 1, der);
	}

	public static <T extends Comparable<T>> void mergesort(T[] array) {
		if (array == null || array.length < 2)
			return;
		@SuppressWarnings("unchecked")
		T[] aux = (T[]) java.lang.reflect.Array.newInstance(array.getClass().getComponentType(), array.length);
		mergesort(array, aux, 0, array.length - 1);
	}

	private static <T extends Comparable<T>> void mergesort(T[] array, T[] aux, int izq, int der) {
		if (izq >= der)
			return;

		int medio = izq + (der - izq) / 2;
		mergesort(array, aux, izq, medio);
		mergesort(array, aux, medio + 1, der);

		merge(array, aux, izq, der, medio);

	}

	private static <T extends Comparable<T>> void merge(T[] array, T[] aux, int izq, int der, int medio) {

		// copio la parte izquierda al array aux
		for (int i = izq; i <= medio; i++) {
			aux[i] = array[i];
		}

		// copio la parte derecha al array aux en orden inverso
		int auxInd = medio + 1;
		for (int j = der; j > medio; j--) {
			aux[auxInd] = array[j];
			auxInd++;
		}

		int i = izq;
		int j = der;

		// fusion
		for (int k = izq; k <= der; k++) { 
			if (aux[i].compareTo(aux[j]) <= 0) { // importante el <= para que el algoritmo sea estable
				array[k] = aux[i];
				i++;
			} else {
				array[k] = aux[j];
				j--;
			}
		}
	}

	public static <T extends Comparable<T>> List<T> patienceSort(List<T> input) {
	    // ---- FASE 1: Construcción de las pilas ----
	    List<Stack<T>> pilas = new ArrayList<>();

	    for (T x : input) {
	        // Búsqueda binaria para encontrar la primera pila cuyo tope >= x
	        int i = binarySearch(pilas, x);
	        if (i == pilas.size()) {
	            // No se encontró -> crear nueva pila
	            pilas.add(new Stack<>());
	        }
	        pilas.get(i).push(x);
	    }

	    // ---- FASE 2: Merge con cola de prioridad ----
	    // La cola guarda (valor del tope, índice de pila)
	    PriorityQueue<Nodo<T>> colaTopes = new PriorityQueue<>();
	    for (int i = 0; i < pilas.size(); i++) {
	        Stack<T> pila = pilas.get(i);
	        colaTopes.offer(new Nodo<>(pila.pop(), i));
	    }

	    List<T> resultado = new ArrayList<>();
	    while (!colaTopes.isEmpty()) {
	        Nodo<T> nodo = colaTopes.poll(); // Extraer mínimo
	        resultado.add(nodo.valorTope);

	        // Si la pila de donde salió aún tiene elementos, meter el nuevo tope
	        Stack<T> pila = pilas.get(nodo.indicePila);
	        if (!pila.isEmpty()) {
	            colaTopes.offer(new Nodo<>(pila.pop(), nodo.indicePila));
	        }
	    }

	    return resultado;
	}

	// Búsqueda binaria sobre los topes de las pilas
	private static <T extends Comparable<T>> int binarySearch(List<Stack<T>> pilas, T x) {
	    int izq = 0, der = pilas.size();
	    while (izq < der) {
	        int medio = (izq + der) / 2;
	        if (pilas.get(medio).peek().compareTo(x) >= 0) {
	            der = medio;
	        } else {
	            izq = medio + 1;
	        }
	    }
	    return izq;
	}

	// Clase auxiliar para guardar tope + pila
	private static class Nodo<T extends Comparable<T>> implements Comparable<Nodo<T>> {
	    T valorTope;
	    int indicePila;

	    Nodo(T valorTope, int indicePila) {
	        this.valorTope = valorTope;
	        this.indicePila = indicePila;
	    }

	    @Override
	    public int compareTo(Nodo<T> otro) {
	        return this.valorTope.compareTo(otro.valorTope);
	    }
	}
}
