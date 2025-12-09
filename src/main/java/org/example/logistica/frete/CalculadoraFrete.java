package org.example.logistica.frete;

import org.example.logistica.dominio.Entrega;

public interface CalculadoraFrete {
    /**
     * Calcula o valor do frete para a entrega recebida.
     * Deve lançar IllegalArgumentException ou uma exceção customizada
     * em entradas inválidas.
     */
    double calcular(Entrega entrega);
}
