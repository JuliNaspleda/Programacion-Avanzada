package grafos;

import java.util.Arrays;

public class Main {
	public static void main(String[] args) {
		String[] nodos = { "Madrid", "Buenos Aires", "Paris" };
		GrafoMatAd g = new GrafoMatAd(3, nodos);

		g.agregarArista("Madrid", "Buenos Aires", 5);
		g.agregarArista("Buenos Aires", "Paris", 7);
		g.agregarArista("Paris", "Madrid", 2);

		System.out.println(g);

		GrafoListAd g2 = new GrafoListAd(3, nodos);

		g2.agregarArista("Madrid", "Buenos Aires", 5);
		g2.agregarArista("Buenos Aires", "Paris", 7);
		g2.agregarArista("Paris", "Madrid", 2);

		System.out.println(g2);

//		System.out.println(Arrays.toString(g2.dijkstra("Buenos Aires")));
//		System.out.println(Arrays.toString(g2.getPredecesores()));

		GrafoListAd g3 = new GrafoListAd(5, new String[] { "A", "B", "C", "D", "E" });
		g3.agregarArista("A", "B", 2);
		g3.agregarArista("A", "C", 4);
		g3.agregarArista("B", "C", 1);
		g3.agregarArista("B", "D", 7);
		g3.agregarArista("C", "E", 3);
		g3.agregarArista("D", "E", 1);

		double[] distg3 = g3.dijkstra("A");

		System.out.println(Arrays.toString(distg3)); // Distancias mínimas desde A
		System.out.println(Arrays.toString(g3.getPredecesores())); // Predecesores

		GrafoMatAd g4 = new GrafoMatAd(5, new String[] { "A", "B", "C", "D", "E" });
		g4.agregarArista("A", "B", 2);
		g4.agregarArista("A", "C", 4);
		g4.agregarArista("B", "C", 1);
		g4.agregarArista("B", "D", 7);
		g4.agregarArista("C", "E", 3);
		g4.agregarArista("D", "E", 1);

		double[] distg4 = g4.dijkstra("A");

		System.out.println(Arrays.toString(distg4)); // Distancias mínimas desde A
		System.out.println(Arrays.toString(g4.getPredecesores())); // Predecesores

	}
}
