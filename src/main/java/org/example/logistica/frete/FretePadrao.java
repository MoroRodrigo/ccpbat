package org.example.logistica.frete;

import org.example.logistica.dominio.Entrega;
import org.example.logistica.dominio.exceptions.FreteInvalidoException;

public class FretePadrao implements CalculadoraFrete {
    @Override
    public double calcular(Entrega entrega) {
        if (entrega == null) throw new FreteInvalidoException("Entrega nula ao calcular frete padrão.");
        return entrega.getPeso() * 1.2;
    }
}
