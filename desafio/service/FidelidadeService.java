package desafio.service;

import desafio.model.Cliente;

import java.math.BigDecimal;

public class FidelidadeService {

    private static final BigDecimal VALOR_MINIMO =
            new BigDecimal("100.00");

    private static final BigDecimal TAXA_CASHBACK =
            new BigDecimal("0.05");

    public BigDecimal calcularDesconto(
            Cliente cliente, BigDecimal total) {

        if (total.compareTo(VALOR_MINIMO) >= 0
                && "OURO".equals(cliente.getNivelFidelidade())) {

            return total.multiply(TAXA_CASHBACK);
        }

        return BigDecimal.ZERO;
    }

    public BigDecimal calcularCashback(BigDecimal total) {

        if(total.compareTo(VALOR_MINIMO) >= 0) {
            return total.multiply(TAXA_CASHBACK);
        }

        return BigDecimal.ZERO;
    }

}
