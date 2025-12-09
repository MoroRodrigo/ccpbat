package org.example.logistica.dominio;

import org.example.logistica.dominio.exceptions.EntregaInvalidaException;

import java.util.Objects;

public final class Entrega {
    private final String endereco;
    private final double peso;
    private final String tipoFrete;
    private final String destinatario;

    public Entrega(String endereco, double peso, String tipoFrete, String destinatario) {
        if (endereco == null || endereco.trim().isEmpty()) {
            throw new EntregaInvalidaException("Endereço não pode ser vazio.");
        }
        if (destinatario == null || destinatario.trim().isEmpty()) {
            throw new EntregaInvalidaException("Destinatário não pode ser vazio.");
        }
        if (peso <= 0) {
            throw new EntregaInvalidaException("Peso deve ser maior que zero.");
        }
        if (tipoFrete == null || tipoFrete.trim().isEmpty()) {
            throw new EntregaInvalidaException("Tipo de frete inválido.");
        }
        this.endereco = endereco.trim();
        this.peso = peso;
        this.tipoFrete = tipoFrete.trim().toUpperCase();
        this.destinatario = destinatario.trim();
    }

    public String getEndereco() {
        return endereco;
    }

    public double getPeso() {
        return peso;
    }

    public String getTipoFrete() {
        return tipoFrete;
    }

    public String getDestinatario() {
        return destinatario;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Entrega entrega = (Entrega) o;
        return Double.compare(entrega.peso, peso) == 0 &&
                endereco.equals(entrega.endereco) &&
                tipoFrete.equals(entrega.tipoFrete) &&
                destinatario.equals(entrega.destinatario);
    }

    @Override
    public int hashCode() {
        return Objects.hash(endereco, peso, tipoFrete, destinatario);
    }

    @Override
    public String toString() {
        return "Entrega{" +
                "endereco='" + endereco + '\'' +
                ", peso=" + peso +
                ", tipoFrete='" + tipoFrete + '\'' +
                ", destinatario='" + destinatario + '\'' +
                '}';
    }
}
