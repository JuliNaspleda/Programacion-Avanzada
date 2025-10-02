package Tareas;

import java.util.Arrays;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		System.out.println("--------GRAN TESORO--------");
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
		
		System.out.println(granTesoro);
		
		System.out.println("--------TORNEO SIN EQUIPOS--------");
		Torneo torneo = new Torneo();
		torneo.agregarParticipante(new Guerrero("Ragnar", 7));
		torneo.agregarParticipante(new Guerrero("Kael", 4));
		torneo.agregarParticipante(new Guerrero("Darius", 9));
		torneo.agregarParticipante(new Guerrero("Ordan", 3));
		
		Guerrero campeon = torneo.jugar();
		System.out.println("Campeon: " + campeon);
		
		torneo.eliminarTodosParticipantes();
		
		System.out.println("--------TORNEO POR EQUIPOS--------");
		
		// Equipo ROJO
        torneo.agregarParticipante(new Guerrero("Ragnar", 7, "ROJO"));
        torneo.agregarParticipante(new Guerrero("Kael",   4, "ROJO"));

        // Equipo AZUL
        torneo.agregarParticipante(new Guerrero("Darius", 9, "AZUL"));
        torneo.agregarParticipante(new Guerrero("Ordan",  3, "AZUL"));

        // Equipo VERDE
        torneo.agregarParticipante(new Guerrero("Lyra",   5, "VERDE"));
        torneo.agregarParticipante(new Guerrero("Milo",   2, "VERDE"));
//		
//		torneo.agregarParticipante(new Guerrero("Ares",   5, "ROJO"));
//		torneo.agregarParticipante(new Guerrero("Boros",  5, "AZUL"));
//		torneo.agregarParticipante(new Guerrero("Crixus", 3, "VERDE"));
//		torneo.agregarParticipante(new Guerrero("Doran",  3, "AMARILLO"));
		
//		torneo.agregarParticipante(new Guerrero("Loki",   9, "AZUL"));
//		torneo.agregarParticipante(new Guerrero("Skoll",  6, "AZUL"));
//		torneo.agregarParticipante(new Guerrero("Hela",   7, "AZUL"));
//		torneo.agregarParticipante(new Guerrero("Fenrir", 4, "AZUL"));
		
//		torneo.agregarParticipante(new Guerrero("Sola", 10, "VERDE"));
//		
//		torneo.agregarParticipante(new Guerrero("Thor", 6, "ROJO"));
//		torneo.agregarParticipante(new Guerrero("Loki", 4, "ROJO"));
//		torneo.agregarParticipante(new Guerrero("Ares", 5, "AZUL"));

        List<Guerrero> campeones = torneo.jugarPorEquipos();
        System.out.println("Campeones: " + campeones);	
        
        System.out.println("--------MIN TO MAX HEAP--------");
        
        int[] minHeap = {0, 1, 3, 5, 7, 9, 11};
        System.out.println("MinHeap: " + Arrays.toString(minHeap));
        MinToMaxHeap.convertir(minHeap);
        System.out.println("MaxHeap: " + Arrays.toString(minHeap));
	}
}
