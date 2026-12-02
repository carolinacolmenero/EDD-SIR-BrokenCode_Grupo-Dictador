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
