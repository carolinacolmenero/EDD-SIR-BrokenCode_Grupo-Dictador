package es.daw.calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

class CalculadoraTest {

    private static final double DELTA = 1e-6;

    @Test
    void crearCalculadora() {
        assertNotNull(new Calculadora());
    }

    @Test
    void operacionesBasicas() {
        assertEquals(5, Calculadora.calcular(1, 2, 3), DELTA);
        assertEquals(-1, Calculadora.calcular(2, 2, 3), DELTA);
        assertEquals(6, Calculadora.calcular(3, 2, 3), DELTA);
        assertEquals(2.5, Calculadora.calcular(4, 5, 2), DELTA);
        assertEquals(0, Calculadora.calcular(4, 5, 0), DELTA);
    }

    @Test
    void potenciaYRaizCuadrada() {
        assertEquals(8, Calculadora.calcular(5, 2, 3), DELTA);
        assertEquals(3, Calculadora.calcular(6, 9, 0), DELTA);
        assertEquals(3, Calculadora.calcular(6, -9, 0), DELTA);
    }

    @Test
    void senoYCosenoEnGrados() {
        assertEquals(1, Calculadora.calcular(7, 90, 0), DELTA);
        assertEquals(0, Calculadora.calcular(8, 90, 0), DELTA);
    }

    @Test
    void conversionesDeTemperatura() {
        assertEquals(212, Calculadora.calcular(9, 100, 0), DELTA);
        assertEquals(100, Calculadora.calcular(10, 212, 0), DELTA);
    }

    @Test
    void conversionesDeDistanciaYPeso() {
        assertEquals(1, Calculadora.calcular(11, 1.60934, 0), DELTA);
        assertEquals(1.60934, Calculadora.calcular(12, 1, 0), DELTA);
        assertEquals(2.20462, Calculadora.calcular(13, 1, 0), DELTA);
        assertEquals(1, Calculadora.calcular(14, 2.20462, 0), DELTA);
    }

    @Test
    void opcionInvalidaDevuelveCero() {
        assertEquals(0, Calculadora.calcular(99, 5, 5), DELTA);
    }

    @Test
    void mensajesDeResultado() {
        assertEquals("La raiz es: 3.0", Calculadora.mensajeResultado(6, 9, 3));
        assertEquals("El seno de 90.0 grados es 1.0", Calculadora.mensajeResultado(7, 90, 1));
        assertEquals("El coseno de 0.0 grados es 1.0", Calculadora.mensajeResultado(8, 0, 1));
        assertEquals("100.0 Celsius son 212.0 Fahrenheit", Calculadora.mensajeResultado(9, 100, 212));
        assertEquals("212.0 Fahrenheit son 100.0 Celsius", Calculadora.mensajeResultado(10, 212, 100));
        assertEquals("1.0 kilometros son 0.62 millas", Calculadora.mensajeResultado(11, 1, 0.62));
        assertEquals("1.0 millas son 1.6 kilometros", Calculadora.mensajeResultado(12, 1, 1.6));
        assertEquals("1.0 kilogramos son 2.2 libras", Calculadora.mensajeResultado(13, 1, 2.2));
        assertEquals("2.2 libras son 1.0 kilogramos", Calculadora.mensajeResultado(14, 2.2, 1));
        assertEquals("", Calculadora.mensajeResultado(99, 1, 1));
    }

    @Test
    void operacionesPorConsola() {
        try (Scanner teclado = new Scanner("2 3")) {
            assertEquals("El resultado final es: 5.0", Calculadora.operarConDosNumeros(1, teclado));
        }

        try (Scanner teclado = new Scanner("9")) {
            assertEquals("La raiz es: 3.0", Calculadora.operarConUnNumero(6, teclado));
        }
    }

    @Test
    void menuManejaErroresYPermiteSalir() {
        String salida = ejecutarCalculadora("texto\n99\n1\n2\n3\n6\n16\n15\n");

        assertTrue(salida.contains("Error: debes escribir un numero valido"));
        assertTrue(salida.contains("Opcion no valida"));
        assertTrue(salida.contains("El resultado final es: 5.0"));
        assertTrue(salida.contains("La raiz es: 4.0"));
        assertTrue(salida.contains("Gracias por usar la calculadora"));
    }

    private String ejecutarCalculadora(String entradas) {
        InputStream entradaOriginal = System.in;
        PrintStream salidaOriginal = System.out;
        ByteArrayOutputStream resultado = new ByteArrayOutputStream();
        PrintStream salida = new PrintStream(resultado);

        try {
            System.setIn(new ByteArrayInputStream(entradas.getBytes()));
            System.setOut(salida);
            Calculadora.main(new String[0]);
        } finally {
            System.setIn(entradaOriginal);
            System.setOut(salidaOriginal);
            salida.close();
        }

        return resultado.toString();
    }
}
