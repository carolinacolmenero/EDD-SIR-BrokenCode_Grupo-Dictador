package es.daw.calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class CalculadoraTest {

    private static final double DELTA = 0.0001;

    // Suma
    @Test
    void sumaPositivos() {
        assertEquals(5.0, Calculadora.calcular(1, 2.0, 3.0), DELTA);
    }

    @Test
    void sumaConCero() {
        assertEquals(7.0, Calculadora.calcular(1, 7.0, 0.0), DELTA);
    }

    @Test
    void sumaNegativos() {
        assertEquals(-8.0, Calculadora.calcular(1, -5.0, -3.0), DELTA);
    }

    // 2. Resta
    @Test
    void testRestar() {
        assertEquals(6.0, Calculadora.calcular(2, 10.0, 4.0), DELTA);
        assertEquals(-6.0, Calculadora.calcular(2, 4.0, 10.0), DELTA);
        assertEquals(2.0, Calculadora.calcular(2, -3.0, -5.0), DELTA);
    }

    // 3. Multiplicación
    @Test
    void testMultiplicar() {
        assertEquals(15.0, Calculadora.calcular(3, 3.0, 5.0), DELTA);
        assertEquals(0.0, Calculadora.calcular(3, 8.0, 0.0), DELTA);
        assertEquals(-12.0, Calculadora.calcular(3, -3.0, 4.0), DELTA);
    }

    // 4. Dividisión
    @Test
    void testDividir() {
        assertEquals(5.0, Calculadora.calcular(4, 10.0, 2.0), DELTA);
        assertEquals(-2.5, Calculadora.calcular(4, -5.0, 2.0), DELTA);
        assertEquals(0.0, Calculadora.calcular(4, 10.0, 0.0), DELTA);
    }

    // 5. Potencia
    @Test
    void testPotencia() {
        assertEquals(8.0, Calculadora.calcular(5, 2.0, 3.0), DELTA);
        assertEquals(1.0, Calculadora.calcular(5, 9.0, 0.0), DELTA);
        assertEquals(0.25, Calculadora.calcular(5, 2.0, -2.0), DELTA);
    }

    // 6. Raiz cuadrada
    @Test
    void testRaizCuadrada() {
        assertEquals(4.0, Calculadora.calcular(6, 16.0, 0.0), DELTA);
        assertEquals(0.0, Calculadora.calcular(6, 0.0, 0.0), DELTA);
        // En tu código actual, pasa negativos a positivo y calcula la raíz
        assertEquals(3.0, Calculadora.calcular(6, -9.0, 0.0), DELTA);
    }
    
}