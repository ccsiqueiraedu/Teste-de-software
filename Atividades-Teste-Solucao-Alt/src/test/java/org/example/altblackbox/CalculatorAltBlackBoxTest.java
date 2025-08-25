package org.example.altblackbox;

import org.example.altcalc.CalculatorAlt;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes de Caixa-Preta da calculadora alternativa.
 */
public class CalculatorAltBlackBoxTest {

    CalculatorAlt calc;

    @BeforeEach
    void init() { calc = new CalculatorAlt(); }

    @Test
    void somaBasica() {
        calc.pressNumber(5);
        calc.pressAdd(3);
        assertEquals(8.0, calc.getDisplay());
    }

    @Test
    void raizNegativoDeveDarErro() {
        calc.pressNumber(-9);
        calc.pressSqrt();
        assertTrue(Double.isNaN(calc.getDisplay()));
    }

    @Test
    void memoriaAcumula() {
        calc.pressNumber(10);
        calc.pressMemoryAdd();
        calc.pressNumber(5);
        calc.pressMemoryRecall();
        assertEquals(10.0, calc.getDisplay());
    }
}
