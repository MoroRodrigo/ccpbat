package org.example.logistica.frete;

import org.example.logistica.dominio.Entrega;
import org.example.logistica.dominio.exceptions.FreteInvalidoException;

public class FreteExpresso implements CalculadoraFrete {
    @Override
    public double calcular(Entrega entrega) {
        if (entrega == null) throw new FreteInvalidoException("Entrega nula ao calcular frete expresso.");
        return entrega.getPeso() * 1.5 + 10;
    }
}
