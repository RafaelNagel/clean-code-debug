package desafioenem.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transacao {

    private final BigDecimal valor;
    private final LocalDateTime data;

    public Transacao(BigDecimal valor, LocalDateTime data) {
        this.valor = valor;
        this.data = data;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public LocalDateTime getData() {
        return data;
    }
}
