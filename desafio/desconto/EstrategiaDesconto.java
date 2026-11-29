package desafio.desconto;

import java.math.BigDecimal;

public interface EstrategiaDesconto {

    String getCodigo();

    BigDecimal aplicar(BigDecimal valor);
}
