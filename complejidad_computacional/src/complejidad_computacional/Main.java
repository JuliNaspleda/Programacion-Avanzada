package complejidad_computacional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		StreetNumbers sn = new StreetNumbers();
		System.out.println(sn.constante(65918161));
		/*
		System.out.println(sn.lineal(11309768));
		System.out.println(sn.cuadratica(332928));
		*/
		Integer[] numeros = {4,6,5,0,7,4,3,3,18,8,12};
		//Integer[] numeros = {1, 4, 4, 4, 4};

		//Ordenamiento.burbujeo(numeros);
		//Ordenamiento.qsort(numeros);
		Ordenamiento.mergesort(numeros);
		System.out.println(Arrays.toString(numeros));
		
		String[] palabras = {"hola", "como", "estas"};
		Ordenamiento.burbujeo(palabras);
		System.out.println(Arrays.toString(palabras));
		
		
		int[] array = {4,6,5,0,7,4,3,3,18,8,12};
		//int[] array = {};
		
		int min = 5;
		int max = 12;
		System.out.println("Cantidad de numeros dentro del rango ("+ min + ", " + max + "): " + ContadorNumerosRango.contarEnArrayDesordenado(array, min, max));
		
		Arrays.sort(array);
		System.out.println("Cantidad de numeros dentro del rango ("+ min + ", " + max + "): " + ContadorNumerosRango.contarEnArrayOrdenadoRec(array, min, max));
		
		List<Integer> arr = Arrays.asList(7, 2, 9, 4, 3, 8, 6, 5, 1,7,1,1,4);
        System.out.println("Original: " + arr);

        List<Integer> sorted = Ordenamiento.patienceSort(arr);
        System.out.println("Ordenado: " + sorted);
	}
}
