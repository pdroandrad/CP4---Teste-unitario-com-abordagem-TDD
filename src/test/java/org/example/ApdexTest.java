// Pedro Abrantes Andrade - RM 558186
package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class ApdexTest {

    private Apdex apdex;

    @BeforeEach
    public void arrange() {
        this.apdex = new Apdex();
    }

    @Test
    public void validarApdexExcelente() {
        double score = apdex.calcApdex(558186, 0, 558186);
        Assertions.assertEquals(1, score, 0.001);
    }

    @Test
    public void validarApdexBom() {
        double score = apdex.calcApdex(553000, 50186, 558186);
        Assertions.assertEquals(0.89, score, 0.001);
    }

    @Test
    public void validarApdexRazoavel() {
        double score = apdex.calcApdex(497400, 60786, 558186);
        Assertions.assertEquals(0.69, score, 0.001);
    }

    @Test
    public void validarApdexRuim() {
        double score = apdex.calcApdex(329100, 90186, 558186);
        Assertions.assertEquals(0.59, score, 0.001);
    }

    @Test
    public void validarApdexInaceitavel() {
        double score = apdex.calcApdex(257300, 140000, 558186);
        Assertions.assertEquals(0.46, score, 0.001);
    }
}
