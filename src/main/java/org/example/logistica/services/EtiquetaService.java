package org.example.logistica.services;

import org.example.logistica.dominio.Entrega;
import org.example.logistica.frete.CalculadoraFrete;

import java.text.NumberFormat;
import java.util.Locale;

public class EtiquetaService {
    private final FreteFactory freteFactory;
    private final PromocaoService promocaoService;
    private final NumberFormat moeda;

    public EtiquetaService(FreteFactory freteFactory, PromocaoService promocaoService) {
        this.freteFactory = freteFactory;
        this.promocaoService = promocaoService;
        this.moeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
    }

    public String gerarEtiqueta(Entrega entrega) {
        double pesoAjustado = promocaoService.aplicarPromocaoPeso(entrega);
        // criar um wrapper temporário de entrega caso precise usar peso ajustado sem criar nova Entrega
        double valorFrete = calcularFreteComPesoAjustado(entrega, pesoAjustado);

        StringBuilder sb = new StringBuilder();
        sb.append("Destinatário: ").append(entrega.getDestinatario()).append("\n");
        sb.append("Endereço: ").append(entrega.getEndereco()).append("\n");
        sb.append("Peso (kg): ").append(String.format("%.2f", pesoAjustado)).append("\n");
        sb.append("Tipo de frete: ").append(entrega.getTipoFrete()).append("\n");
        sb.append("Valor do Frete: ").append(moeda.format(valorFrete)).append("\n");
        return sb.toString();
    }

    public String gerarResumo(Entrega entrega) {
        double valorFrete = calcularFrete(entrega);
        return String.format("Pedido para %s com frete tipo %s no valor de %s",
                entrega.getDestinatario(), entrega.getTipoFrete(), moeda.format(valorFrete));
    }

    public double calcularFrete(Entrega entrega) {
        return calcularFreteComPesoAjustado(entrega, promocaoService.aplicarPromocaoPeso(entrega));
    }

    private double calcularFreteComPesoAjustado(Entrega entrega, double pesoAjustado) {
        CalculadoraFrete calculadora = freteFactory.obter(entrega.getTipoFrete());
        // Criar uma cópia anônima de Entrega para calcular com peso ajustado — ou passar peso ao método
        Entrega temp = new Entrega(entrega.getEndereco(), pesoAjustado, entrega.getTipoFrete(), entrega.getDestinatario());
        return calculadora.calcular(temp);
    }
}
