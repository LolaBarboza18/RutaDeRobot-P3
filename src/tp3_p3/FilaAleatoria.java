package tp3_p3;

import java.util.Random;

public class FilaAleatoria {
	private int [] fila;
	private Random rand = new Random();
	
	public FilaAleatoria(int f) {
		fila = new int [f]; 		
		for (int i = 0; i < f; i++) {
			fila [i]= rand.nextBoolean() ? 1 : -1 ;		
		}
		
	}
	public int [] darFila() {
		return  fila.clone();
	}

}
