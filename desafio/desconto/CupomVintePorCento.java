package desafio.desconto;

import java.math.BigDecimal;

public class CupomVintePorCento implements EstrategiaDesconto {

    @Override
    public String getCodigo() {
        return "DESC20";
    }

    @Override
    public BigDecimal aplicar(BigDecimal valor) {
        return valor.multiply(new BigDecimal("0.80"));
    }
}