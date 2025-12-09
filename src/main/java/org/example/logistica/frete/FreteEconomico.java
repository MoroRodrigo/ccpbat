package org.example.logistica.frete;

import org.example.logistica.dominio.Entrega;
import org.example.logistica.dominio.exceptions.FreteInvalidoException;

public class FreteEconomico implements CalculadoraFrete {
    @Override
    public double calcular(Entrega entrega) {
        if (entrega == null) throw new FreteInvalidoException("Entrega nula ao calcular frete econômico.");
        return Math.max(0, entrega.getPeso() * 1.1 - 5);
    }
}
