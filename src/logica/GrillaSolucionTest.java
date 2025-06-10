package logica;


import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

import logica.CaminoValido;
import logica.Grilla;
import logica.GrillaSolucion;

public class GrillaSolucionTest {

    private Grilla grilla;
    private CaminoValido camino;
    private GrillaSolucion grillaSolucion;

    @Before
    public void setUp() {
        Integer[][] matriz = {
            {1, -1},
            {1, 0}
        };
        grilla = new Grilla(matriz);
        camino = new CaminoValido(grilla);
        camino.encontrarCaminosSinPoda();
        grillaSolucion = new GrillaSolucion(camino, grilla);
    }

    @Test
    public void CrearSolucionInicialTest() {
        boolean[][] solucion = grillaSolucion.getSolucion();

        assertNotNull(solucion);
        assertEquals(grilla.getMatriz().length, solucion.length);
        assertEquals(grilla.getMatriz()[0].length, solucion[0].length);

        int casillasMarcadas = contarCasillasMarcadas(solucion);
        assertTrue(casillasMarcadas >= 2);
    }

    @Test
    public void MostrarYPasarDeSolucionTest() {
        boolean[][] solucionInicial = grillaSolucion.getSolucion();
        boolean[][] copia = copiar(solucionInicial);
        grillaSolucion.pasarASiguienteSolucion();
        boolean[][] nuevaSolucion = grillaSolucion.getSolucion();

        // Si hay mas de un camino valido, las soluciones deberian ser diferentes
        if (camino.getCaminosEncontrados() > 1) {
            assertFalse(mismasSoluciones(copia, nuevaSolucion));
        } else {
            // Si hay una solución, son iguales
            assertTrue(mismasSoluciones(copia, nuevaSolucion));
        }
    }

    
    
    // copiar matriz 
    private boolean[][] copiar(boolean[][] matriz) {
        boolean[][] copia = new boolean[matriz.length][matriz[0].length];
        for (int i = 0; i < matriz.length; i++) {
            System.arraycopy(matriz[i], 0, copia[i], 0, matriz[0].length);
        }
        return copia;
    }

    //comparar dos soluciones
    private boolean mismasSoluciones(boolean[][] a, boolean[][] b) {
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                if (a[i][j] != b[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }
    
    
    private int contarCasillasMarcadas(boolean[][] solucion) {
        int casillasMarcadas = 0;
        for (int i = 0; i < solucion.length; i++) {
            for (int j = 0; j < solucion[0].length; j++) {
                if (solucion[i][j]) {
                    casillasMarcadas++;
                }
            }
        }
        return casillasMarcadas;
    }

}
