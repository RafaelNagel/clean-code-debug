package desafio.desconto;

import java.math.BigDecimal;

public class CupomDezPorCento implements EstrategiaDesconto {

    @Override
    public String getCodigo() {
        return "DESC10";
    }

    @Override
    public BigDecimal aplicar(BigDecimal valor) {
        return valor.multiply(new BigDecimal("0.90"));
    }
}
