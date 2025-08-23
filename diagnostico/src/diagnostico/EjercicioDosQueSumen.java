package diagnostico;

import java.util.Set;
import java.util.TreeSet;

public class EjercicioDosQueSumen {

	public static boolean hasTwoSum(int[] nums, int target) {
		boolean existen = false;
		Set<Integer> arbol = new TreeSet<>();

		// cargamos el arbol con los elementos del array
		for (int i = 0; i < nums.length; i++) {
			arbol.add(nums[i]);
		}

		for (int i = 0; i < nums.length && !existen; i++) {
			int elemento = nums[i];
			int complemento = target - elemento;
			if (complemento != elemento && arbol.contains(complemento))
				existen = true;
		}

		return existen;
	}
}
