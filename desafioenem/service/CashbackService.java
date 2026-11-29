package desafioenem.service;

import desafioenem.model.Conta;

import java.math.BigDecimal;

public class CashbackService {

    public BigDecimal aplicar(
            Conta conta,
            BigDecimal valor,
            int quantidadeTransacoes) {

        if (quantidadeTransacoes < 2) {
            return valor;
        }

        if ("GOLD".equals(conta.getCategoriaVip())) {

            BigDecimal cashback = valor.multiply(
                    new BigDecimal("0.01")
            );

            return valor.subtract(cashback);
        }

        return valor;
    }
}