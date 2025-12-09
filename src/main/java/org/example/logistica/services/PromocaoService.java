package org.example.logistica.services;

import org.example.logistica.dominio.Entrega;

/**
 * Serviço que aplica promoções.
 * Implementado separado para evitar responsabilidade mista.
 */
public class PromocaoService {
    /**
     * Retorna um novo peso ajustado por promoção (não altera a Entrega imutável).
     * Exemplo: se peso > 10, reduz 1 (mesma regra do legado, mas isolada).
     */
    public double aplicarPromocaoPeso(Entrega entrega) {
        if (entrega == null) return 0;
        if (entrega.getPeso() > 10) {
            return Math.max(0, entrega.getPeso() - 1);
        }
        return entrega.getPeso();
    }
}
