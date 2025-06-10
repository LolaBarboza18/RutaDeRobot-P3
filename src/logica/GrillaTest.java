package logica;

import static org.junit.Assert.*;

import java.io.IOException;

import org.junit.Test;

public class GrillaTest {

    @Test
    public void CargaGrillaArchivoTest() throws IllegalArgumentException, IOException {      
        // Crear instancia de Grilla cargando desde archivo
        Grilla grilla = new Grilla("grilla 3x8.txt");
        
        Integer[][] matriz = grilla.getMatriz();
        
        //Matriz no nula, cantidad de filas y columnas y que sea 1 o -1
        assertNotNull( matriz);
        assertEquals(3, matriz.length);
        assertEquals(8, matriz[0].length);
        assertTrue(verificarContenido(matriz));
    }
    
    @Test (expected =Exception.class)
	 public void archivoInvalido() throws IllegalArgumentException, IOException {
		 Grilla grilla = new Grilla("grilla.txt");
	 }
    
    @Test
    public void ConstructorAleatorioTest() {
        int filas = 5;
        int columnas = 7;
        Grilla grilla = new Grilla(filas, columnas);
        Integer[][] matriz = grilla.getMatriz();

        assertNotNull(matriz);
        assertEquals(filas, matriz.length);
        assertEquals(columnas, matriz[0].length);
        assertTrue(verificarContenido(matriz));

    }
  
	@Test
    public void ConstructorConMatrizExistenteTest() {
        Grilla grilla = new Grilla(grillaEjemplo());

        Integer[][] matriz = grilla.getMatriz();
        assertNotNull(matriz);
        assertEquals(2, matriz.length);
        assertEquals(3, matriz[0].length);
        assertTrue(verificarContenido(matriz));
    }
	
	 @Test (expected = IllegalArgumentException.class)
	 public void parametrosInvalidos() {
		 Grilla grilla = new Grilla(-1,10);
	 }
	
	@Test
    public void DarElementoTest() {
        Grilla grilla = new Grilla(grillaEjemplo());

        assertEquals(1, grilla.darElemento(0, 0));
        assertEquals(-1, grilla.darElemento(0, 1));
        assertEquals(1, grilla.darElemento(0, 2));
        assertEquals(-1, grilla.darElemento(1, 0));
        assertEquals(1, grilla.darElemento(1, 1));
        assertEquals(-1, grilla.darElemento(1, 2));
    }
	
    private boolean verificarContenido(Integer[][] matriz) {
		boolean ret = true;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                Integer valor = matriz[i][j];
                ret = ret &&(valor == 1 || valor == -1);
            }
        }
		return ret;
	}
    
    private Integer [][] grillaEjemplo(){
    	Integer[][] matrizInicial = {
                {1, -1, 1},
                {-1, 1, -1} };
 
        return matrizInicial;
    }
}