package org.example.altcalc;

/**
 * Uma versão alternativa da calculadora com outros defeitos propositais.
 */
public class CalculatorAlt {
    private double memory = 0.0;
    private double display = 0.0;

    public double getDisplay() { return display; }

    public void pressNumber(double n) { display = n; }

    public void pressAdd(double n) { display = display + n; }

    public void pressSub(double n) { display = display - n; }

    public void pressMul(double n) { display = display * n; }

    public void pressDiv(double n) { display = display / n; } // BUG: não trata divisão por zero

    public void pressSqrt() { display = Math.sqrt(display); } // BUG: raiz de negativo vira NaN sem mensagem

    public void pressMemoryAdd() { memory += display; }

    public void pressMemoryRecall() { display = memory; } // BUG: não limpa após recall
}
