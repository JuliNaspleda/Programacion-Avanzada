package pa.matrix;

import java.util.Arrays;

public class Main {
	public static void main(String[] args) {
		int[][] mat = { { 0,  1,  6,  9, 11,  44,  64 },
					    { 2,  8, 10, 15, 17,  68,  88 },
					    { 3, 12, 14, 19, 21,  84, 104 },	
					    { 4, 16, 18, 23, 25,  90, 120 },
					    { 5, 20, 22, 27, 29, 100, 136 },
					    { 6, 24, 26, 31, 33, 132, 152 },
					    { 7, 28, 30, 35, 37, 148, 168 } };
		
		Neo neo = new Neo();
		System.out.println(Arrays.toString(neo.buscarAgenteSmith(mat, 100)));
	}
	
	
}
