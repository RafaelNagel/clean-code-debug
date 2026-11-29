package desafioenem.service;

import desafioenem.model.MeioPagamento;

import java.math.BigDecimal;

public class CalculadoraPagamento {

    public BigDecimal calcular(BigDecimal valor, MeioPagamento meio) {

        return switch (meio) {
            case CREDITO -> valor.multiply(new BigDecimal("1.05"));
            case DEBITO -> valor.multiply(new BigDecimal("1.02"));
            case PIX -> valor;
        };
    }
}
