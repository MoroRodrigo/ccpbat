package org.example.logistica;

import org.example.logistica.dominio.Entrega;
import org.example.logistica.frete.FreteEconomico;
import org.example.logistica.frete.FreteExpresso;
import org.example.logistica.frete.FretePadrao;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculadoraFreteTest {

    @Test
    void freteExpressoCalculaCorretamente() {
        FreteExpresso calc = new FreteExpresso();
        Entrega entrega = new Entrega("end", 10, "EXP", "A");

        double esperado = 10 * 1.5 + 10;
        double resultado = calc.calcular(entrega);

        assertEquals(esperado, resultado);
    }

    @Test
    void fretePadraoCalculaCorretamente() {
        FretePadrao calc = new FretePadrao();
        Entrega entrega = new Entrega("end", 5, "PAD", "A");

        double esperado = 5 * 1.2;
        double resultado = calc.calcular(entrega);

        assertEquals(esperado, resultado);
    }

    @Test
    void freteEconomicoNaoFicaNegativo() {
        FreteEconomico calc = new FreteEconomico();
        Entrega entrega = new Entrega("end", 1, "ECO", "A");

        double esperado = Math.max(0, 1 * 1.1 - 5);
        double resultado = calc.calcular(entrega);

        assertEquals(esperado, resultado);
    }
}
