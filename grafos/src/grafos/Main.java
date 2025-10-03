package grafos;

public class Main {
	public static void main(String[] args) {
		String[] nodos = {"Madrid", "Buenos Aires", "Paris"};
		GrafoMatAd<Integer> g = new GrafoMatAd<>(3, nodos, 0);

		g.agregarArista("Madrid", "Buenos Aires", 5);
		g.agregarArista("Buenos Aires", "Paris", 7);
		g.agregarArista("Paris", "Madrid", 2);

		System.out.println(g);
	}
}
