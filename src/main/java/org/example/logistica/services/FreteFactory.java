package org.example.logistica.services;

import org.example.logistica.dominio.exceptions.FreteInvalidoException;
import org.example.logistica.frete.*;

import java.util.Map;
import java.util.HashMap;

public class FreteFactory {
    private final Map<String, CalculadoraFrete> estrategias = new HashMap<>();

    public FreteFactory() {
        // registrar estratégias padrão
        estrategias.put("EXP", new FreteExpresso());
        estrategias.put("PAD", new FretePadrao());
        estrategias.put("ECO", new FreteEconomico());
    }

    public CalculadoraFrete obter(String codigo) {
        if (codigo == null) throw new FreteInvalidoException("Código de frete nulo.");
        CalculadoraFrete calc = estrategias.get(codigo.toUpperCase());
        if (calc == null) throw new FreteInvalidoException("Tipo de frete desconhecido: " + codigo);
        return calc;
    }

    // Permite registrar novas estratégias sem alterar código existente (Aberto-Fechado)
    public void registrar(String codigo, CalculadoraFrete calculadora) {
        estrategias.put(codigo.toUpperCase(), calculadora);
    }
}
