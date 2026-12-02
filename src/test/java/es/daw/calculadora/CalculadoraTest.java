package es.daw.calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class CalculadoraTest {
  // Suma  
@Test
    void sumaPositivos() {
        assertEquals(5.0, Calculadora.calcular(1, 2.0, 3.0), 0.0001);
    }

    @Test
    void sumaConCero() {
        assertEquals(7.0, Calculadora.calcular(1, 7.0, 0.0), 0.0001);
    }

    @Test
    void sumaNegativos() {
        assertEquals(-8.0, Calculadora.calcular(1, -5.0, -3.0), 0.0001);
    }

}

// 2. Restar
    @Test
    void testRestar() {
        assertEquals(6.0, Calculadora.calcular(2, 10.0, 4.0), DELTA);
        assertEquals(-6.0, Calculadora.calcular(2, 4.0, 10.0), DELTA);
        assertEquals(2.0, Calculadora.calcular(2, -3.0, -5.0), DELTA);
    }
    