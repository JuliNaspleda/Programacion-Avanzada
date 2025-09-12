package division_y_conquista;

import java.util.Arrays;

public class Main {
	public static void main(String[] args) {
		int[] array = {5,3,10,6,2,8};
		
		System.out.println("ARRAY: " + Arrays.toString(array));
		
		System.out.println(EjMaxYMin.obtenerMaximo(array));
		System.out.println(EjMaxYMin.obtenerMinimo(array));
		
		System.out.print("SUMA DE LOS ELEMENTOS DEL ARRAY: ");
		System.out.println(EjSumarArray.sumarElementosDivYConq(array));
		
		System.out.println(EjPotencia.pow(2,4));
	}
	
	
}
