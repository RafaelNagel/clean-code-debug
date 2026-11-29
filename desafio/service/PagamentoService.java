package desafio.service;

import desafio.model.Cliente;

import java.math.BigDecimal;

public class PagamentoService {

    public boolean realizarPagamento(
            Cliente cliente, BigDecimal valor) {

        if (cliente.getSaldo().compareTo(valor) < 0) {
            return false;
        }

        cliente.debitar(valor);
        return true;
    }
}
