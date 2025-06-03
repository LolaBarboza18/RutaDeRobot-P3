package tp3_p3;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class Grilla {
	
	private Integer[][] matriz;
	private int n;
	private int m;
	
	public Grilla (Integer [][] grilla) {
		this.n= grilla.length;
		this.m= grilla[0].length;
		this.matriz = grilla ;
	}
	
	public Integer[][] getMatriz(){
		Integer[][] grilla = new Integer [n][m];
		for (int fila = 0; fila < n; fila++) {
			for (int colum = 0;  colum< m; colum ++) {
				grilla [fila][colum]= matriz[fila][colum];		
			}
		}
		return grilla;
	}
	
	public int darElemento (int fila, int col) {
		return matriz[fila][col];
	}
	
	
	public void mostrarMatriz() {
		if (matriz == null){
			return;
		}
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				System.out.print(matriz[i][j] + " ");
	        }
	        System.out.println();
		}
	}
	
	
	
	public Grilla(String nombreDeArchivo) {
	    try (BufferedReader reader = new BufferedReader(
	            new InputStreamReader(new FileInputStream(nombreDeArchivo), StandardCharsets.UTF_8))) {
	        
	        List<Integer[]> filas = new ArrayList<>();
	        String linea;

	        while ((linea = reader.readLine()) != null) {
	            if (linea.trim().isEmpty()) continue;

	            String[] valores = linea.split(",");
	            Integer[] fila = new Integer[valores.length];

	            for (int i = 0; i < valores.length; i++) {
	                fila[i] = Integer.parseInt(valores[i].trim());
	            }
	            filas.add(fila);
	        }

	        // Cargar dimensiones
	        this.n = filas.size();
	        this.m = filas.get(0).length;

	        // Pasar a matriz
	        this.matriz = new Integer[n][m];
	        for (int i = 0; i < n; i++) {
	            this.matriz[i] = filas.get(i);
	        }


	    } catch (IOException e) {
	        System.err.println("Error al leer el archivo: " + e.getMessage());
	    } catch (NumberFormatException e) {
	        System.err.println("Formato incorrecto en el archivo: " + e.getMessage());
	    }
	}

}
