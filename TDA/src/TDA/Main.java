package TDA;

import java.util.ArrayList;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		
		int[] array = {4,1,9,7,3,6,5,57,12,0,74,20};
		
		Monticulo<Integer> monticuloMin = new Monticulo<>();
		
		for (int i = 0; i < array.length; i++) {
			monticuloMin.poner(array[i], array[i]);
		}
		
		List<Integer> res = new ArrayList<>();
		Integer minimo;
		while((minimo = monticuloMin.sacar()) != null) {
			res.add(minimo);
		}
		
		System.out.println(res.toString());
	}
}
