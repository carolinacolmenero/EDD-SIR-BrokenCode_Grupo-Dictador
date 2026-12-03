package es.daw.calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CalculadoraTest {

    private static final double DELTA = 1e-6;

    @Test
    void sumar() {
        assertEquals(5, Calculadora.calcular(1, 2, 3), DELTA);
    }

    @Test
    void restar() {
        assertEquals(-1, Calculadora.calcular(2, 2, 3), DELTA);
    }

    @Test
    void multiplicar() {
        assertEquals(6, Calculadora.calcular(3, 2, 3), DELTA);
    }

    @Test
    void dividir() {
        assertEquals(2.5, Calculadora.calcular(4, 5, 2), DELTA);
    }

    @Test
    void dividirEntreCeroDevuelveCero() {
        assertEquals(0, Calculadora.calcular(4, 5, 0), DELTA);
    }

    @Test
    void potencia() {
        assertEquals(8, Calculadora.calcular(5, 2, 3), DELTA);
    }

    @Test
    void raizCuadrada() {
        assertEquals(3, Calculadora.calcular(6, 9, 0), DELTA);
        assertEquals(3, Calculadora.calcular(6, -9, 0), DELTA);
    }

    @Test
    void senoEnGrados() {
        assertEquals(1, Calculadora.calcular(7, 90, 0), DELTA);
    }

    @Test
    void cosenoEnGrados() {
        assertEquals(0, Calculadora.calcular(8, 90, 0), DELTA);
    }

    @Test
    void celsiusAFahrenheit() {
        assertEquals(212, Calculadora.calcular(9, 100, 0), DELTA);
    }

    @Test
    void fahrenheitACelsius() {
        assertEquals(100, Calculadora.calcular(10, 212, 0), DELTA);
    }

    @Test
    void kilometrosAMillas() {
        assertEquals(1, Calculadora.calcular(11, 1.60934, 0), DELTA);
    }

    @Test
    void millasAKilometros() {
        assertEquals(1.60934, Calculadora.calcular(12, 1, 0), DELTA);
    }

    @Test
    void kilogramosALibras() {
        assertEquals(2.20462, Calculadora.calcular(13, 1, 0), DELTA);
    }

    @Test
    void librasAKilogramos() {
        assertEquals(1, Calculadora.calcular(14, 2.20462, 0), DELTA);
    }

    @Test
    void opcionInvalidaDevuelveCero() {
        assertEquals(0, Calculadora.calcular(99, 5, 5), DELTA);
    }
}
