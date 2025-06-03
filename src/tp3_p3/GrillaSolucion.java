package tp3_p3;

import java.util.ArrayList;


public class GrillaSolucion {
	
	private CaminoValido camino;
	private Grilla grilla;
	private boolean [][] solucion;
	private int nroSolucion;
	
	
	public GrillaSolucion (CaminoValido c, Grilla g, int sol) {
		this.camino = c;
		this.grilla= g; 
		this.solucion= new boolean [g.getMatriz().length][g.getMatriz()[0].length];
		this.nroSolucion = sol;
	}
	
	public void mostrarSolucion(int nroSolucion) {
		 ArrayList<int[]> estaciones = camino.getSolucion(nroSolucion);		 
		 for (int[] est : estaciones) {
			 solucion[est[0]][est[1]]= true;
			
		}
	}
	


}
