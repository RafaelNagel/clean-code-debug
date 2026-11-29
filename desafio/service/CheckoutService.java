package desafio.service;

import desafio.desconto.EstrategiaDesconto;
import desafio.exception.CupomInvalidoException;
import desafio.model.Cliente;

import java.math.BigDecimal;
import java.util.List;

public class CheckoutService {

    private final List<EstrategiaDesconto> estrategias;
    private final FidelidadeService fidelidadeService;
    private final PagamentoService pagamentoService;

    public CheckoutService(List<EstrategiaDesconto> estrategias,
                           FidelidadeService fidelidadeService,
                           PagamentoService pagamentoService) {
        this.estrategias = estrategias;
        this.fidelidadeService = fidelidadeService;
        this.pagamentoService = pagamentoService;
    }

    public int fecharCompra(
            Cliente cliente,
            BigDecimal valorCompra,
            String cupom) {

        if (cliente == null
                || valorCompra == null
                || valorCompra.signum() <= 0
                || !cliente.isAtivo()) {

            return 3;
        }

        try {
            BigDecimal total = aplicarCupom(valorCompra, cupom);
            BigDecimal descontoFidelidade =
                    fidelidadeService.calcularDesconto(cliente, total);
            total = total.subtract(descontoFidelidade);

            if (!pagamentoService.realizarPagamento(cliente, total)) {
                return 2;
            }

            BigDecimal cashback =
                    fidelidadeService.calcularCashback(total);

            System.out.println(
                    "Compra aprovada para " + cliente.getNome()
                            + ". Total pago: " + total
            );

            return 1;
        } catch (CupomInvalidoException e) {
            return 3;
        }
    }

    private BigDecimal aplicarCupom(
            BigDecimal valor, String codigo) {

        if (codigo == null) {
            return valor;
        }

        return estrategias.stream()
                .filter(estrategia ->
                        estrategia.getCodigo().equals(codigo))
                .findFirst()
                .orElseThrow(() ->
                        new CupomInvalidoException("Cupom inválido"))
                .aplicar(valor);
    }
}
