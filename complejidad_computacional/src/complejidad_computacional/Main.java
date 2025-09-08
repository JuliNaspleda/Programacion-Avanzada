package complejidad_computacional;

import java.util.Arrays;

public class Main {
	public static void main(String[] args) {
		StreetNumbers sn = new StreetNumbers();
		/*
		System.out.println(sn.constante(65918161));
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
	}
}
