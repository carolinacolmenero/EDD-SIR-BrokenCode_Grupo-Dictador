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

    // Resta
    @Test
    void testRestar() {
        assertEquals(6.0, Calculadora.calcular(2, 10.0, 4.0), DELTA);
        assertEquals(-6.0, Calculadora.calcular(2, 4.0, 10.0), DELTA);
        assertEquals(2.0, Calculadora.calcular(2, -3.0, -5.0), DELTA);
    }

    // Multiplicación
    @Test
    void testMultiplicar() {
        assertEquals(15.0, Calculadora.calcular(3, 3.0, 5.0), DELTA);
        assertEquals(0.0, Calculadora.calcular(3, 8.0, 0.0), DELTA);
        assertEquals(-12.0, Calculadora.calcular(3, -3.0, 4.0), DELTA);
    }

    // Dividisión
    @Test
    void testDividir() {
        assertEquals(5.0, Calculadora.calcular(4, 10.0, 2.0), DELTA);
        assertEquals(-2.5, Calculadora.calcular(4, -5.0, 2.0), DELTA);
        assertEquals(0.0, Calculadora.calcular(4, 10.0, 0.0), DELTA);
    }

    // Potencia
    @Test
    void testPotencia() {
        assertEquals(8.0, Calculadora.calcular(5, 2.0, 3.0), DELTA);
        assertEquals(1.0, Calculadora.calcular(5, 9.0, 0.0), DELTA);
        assertEquals(0.25, Calculadora.calcular(5, 2.0, -2.0), DELTA);
    }

    // Raiz cuadrada
    @Test
    void testRaizCuadrada() {
        assertEquals(4.0, Calculadora.calcular(6, 16.0, 0.0), DELTA);
        assertEquals(0.0, Calculadora.calcular(6, 0.0, 0.0), DELTA);
        assertEquals(3.0, Calculadora.calcular(6, -9.0, 0.0), DELTA);
    }
    
    // Seno
    @Test
    void testSeno() {
        assertEquals(0.0, Calculadora.calcular(7, 0.0, 0.0), DELTA);
        assertEquals(Math.sin(1.0), Calculadora.calcular(7, 1.0, 0.0), DELTA);
    }

    // oseno
    @Test
    void testCoseno() {
        assertEquals(1.0, Calculadora.calcular(8, 0.0, 0.0), DELTA);
        assertEquals(Math.cos(60.0 * 3.14 / 180.0), Calculadora.calcular(8, 60.0, 0.0), DELTA);
    }

    // Celsius a Fahrenheit
    @Test
    void testCelsiusAFahrenheit() {
        assertEquals(32.0, Calculadora.calcular(9, 0.0, 0.0), DELTA);
        assertEquals(212.0, Calculadora.calcular(9, 100.0, 0.0), DELTA);
    }

    // Fahrenheit a Celsius
    @Test
    void testFahrenheitACelsius() {
        assertEquals(32.0 - (32.0 / 1.8), Calculadora.calcular(10, 32.0, 0.0), DELTA);
        assertEquals(68.0 - (32.0 / 1.8), Calculadora.calcular(10, 68.0, 0.0), DELTA);
    }

    // Kilometros a millas
    @Test
    void testKilometrosAMillas() {
        assertEquals(0.0, Calculadora.calcular(11, 0.0, 0.0), DELTA);
        assertEquals(10.0 / 1.60934, Calculadora.calcular(11, 10.0, 0.0), DELTA);
    }

    // Millas a kilometros
    @Test
    void testMillasAKilometros() {
        assertEquals(0.0, Calculadora.calcular(12, 0.0, 0.0), DELTA);
        assertEquals(10.0 * 1.60934, Calculadora.calcular(12, 10.0, 0.0), DELTA);
    }

    // Libras a kilogramos
    @Test
    void testLibrasAKilogramos() {
        assertEquals(0.0, Calculadora.calcular(14, 0.0, 0.0), DELTA);
        assertEquals(5.0, Calculadora.calcular(14, 11.0, 0.0), DELTA);
    }

    // Kilogramos a libras
    @Test
    void testKilogramosALibras() {
        assertEquals(0.0, Calculadora.calcular(13, 0.0, 0.0), DELTA);
        assertEquals(22.0, Calculadora.calcular(13, 10.0, 0.0), DELTA);
    }

    // Opción que no existe
    @Test
    void testOpcionNoValida() {
        assertEquals(0.0, Calculadora.calcular(99, 5.0, 5.0), DELTA);
    }
}