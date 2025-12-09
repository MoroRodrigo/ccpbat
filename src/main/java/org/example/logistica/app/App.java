package org.example.logistica.app;

import org.example.logistica.dominio.Entrega;
import org.example.logistica.services.EtiquetaService;
import org.example.logistica.services.FreteFactory;
import org.example.logistica.services.PromocaoService;

public class App 
{
    public static void main(String[] args) {
        FreteFactory factory = new FreteFactory();
        PromocaoService promocao = new PromocaoService();
        EtiquetaService etiquetaService = new EtiquetaService(factory, promocao);

        Entrega entrega = new Entrega("Rua das Flores, 123", 12.5, "EXP", "João Silva");
        System.out.println(etiquetaService.gerarEtiqueta(entrega));
        System.out.println(etiquetaService.gerarResumo(entrega));
    }
}
