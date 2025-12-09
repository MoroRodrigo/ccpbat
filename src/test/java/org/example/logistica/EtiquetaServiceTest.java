package org.example.logistica;

import org.example.logistica.dominio.Entrega;
import org.example.logistica.services.EtiquetaService;
import org.example.logistica.services.FreteFactory;
import org.example.logistica.services.PromocaoService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class EtiquetaServiceTest {

    @Test
    void gerarResumoRetornaTextoEsperado() {
        FreteFactory factory = new FreteFactory();
        PromocaoService promo = new PromocaoService();
        EtiquetaService service = new EtiquetaService(factory, promo);

        Entrega entrega = new Entrega("Rua A", 2.0, "PAD", "Maria");

        String resumo = service.gerarResumo(entrega);

        assertTrue(resumo.contains("Maria"));
        assertTrue(resumo.contains("PAD"));
    }
}
