package desafioenem.model;

import java.math.BigDecimal;

public class Conta {

    private String id;
    private String email;
    private String pais;
    private String categoriaVip;
    private BigDecimal saldo;
    private boolean ativa;
    private boolean bloqueada;

    public Conta(String id, String email,
                 String pais, String categoriaVip, BigDecimal saldo) {
        this.id = id;
        this.email = email;
        this.pais = pais;
        this.categoriaVip = categoriaVip;
        this.saldo = saldo;
    }

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPais() {
        return pais;
    }

    public String getCategoriaVip() {
        return categoriaVip;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public boolean isBloqueada() {
        return bloqueada;
    }

    public void debitar(BigDecimal valor) {
        this.saldo = this.saldo.subtract(valor);
    }

    public void bloquear() {
        this.bloqueada = true;
    }
}
