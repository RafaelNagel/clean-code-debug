package desafio.model;

import java.math.BigDecimal;

public class Cliente {

    private String nome;
    private String nivelFidelidade;
    private BigDecimal saldo;
    private Boolean ativo;

    public Cliente(String nome, String nivelFidelidade, BigDecimal saldo, Boolean ativo) {
        this.nome = nome;
        this.nivelFidelidade = nivelFidelidade;
        this.saldo = saldo;
        this.ativo = ativo;
    }

    public String getNome() {
        return nome;
    }

    public String getNivelFidelidade() {
        return nivelFidelidade;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public Boolean isAtivo() {
        return ativo;
    }

    public void debitar(BigDecimal valor) {
        if (valor == null || valor.signum() <= 0) {
            throw new IllegalArgumentException("Valor inválido.");
        }

        if (saldo.compareTo(valor) < 0) {
            throw new IllegalStateException("Saldo insuficiente.");
        }

        saldo = saldo.subtract(valor);
    }

    public void adicionarSaldo(BigDecimal valor) {
        if (valor == null || valor.signum() <= 0) {
            throw new IllegalArgumentException("Valor inválido.");
        }

        saldo.add(valor);
    }
}
