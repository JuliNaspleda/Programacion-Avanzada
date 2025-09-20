package Tareas;

import java.util.List;

public class Main {
	public static void main(String[] args) {
		MisionReliquias mision = new MisionReliquias();

		mision.agregarGemaGuardianes(new Gema("Zafiro Neblina", 2));
		mision.agregarGemaGuardianes(new Gema("Esmeralda Antigua", 5));
		mision.agregarGemaGuardianes(new Gema("Topacio Áureo", 4));
		mision.agregarGemaGuardianes(new Gema("Amatista Celestial", 7));

		mision.agregarGemaConquistadores(new Gema("Diamante Radiante", 7));
		mision.agregarGemaConquistadores(new Gema("Jade Profundo", 3));
		mision.agregarGemaConquistadores(new Gema("Rubí Carmesí", 5));
		mision.agregarGemaConquistadores(new Gema("Ópalo de Fuego", 6));
		
		List<Gema> granTesoro = mision.obtenerGranTesoro(4);
		
		System.out.println(granTesoro.toString());
	}
}
