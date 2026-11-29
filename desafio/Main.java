package desafio;

import desafio.desconto.CupomDezPorCento;
import desafio.desconto.CupomVintePorCento;
import desafio.desconto.EstrategiaDesconto;
import desafio.model.Cliente;
import desafio.service.CheckoutService;
import desafio.service.FidelidadeService;
import desafio.service.PagamentoService;

import java.math.BigDecimal;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<EstrategiaDesconto> cupons = List.of(
                new CupomDezPorCento(),
                new CupomVintePorCento()
        );

        CheckoutService checkout = new CheckoutService(
                cupons,
                new FidelidadeService(),
                new PagamentoService()
        );

        Cliente cliente = new Cliente(
                "Ana Silva",
                "OURO",
                new BigDecimal("500.00"),
                true
        );

        System.out.println("Saldo antes: " + cliente.getSaldo());

        int status = checkout.fecharCompra(
                cliente,
                new BigDecimal("200.00"),
                "DESC10"
        );

        System.out.println("Status retornado: " + status);
        System.out.println("Saldo depois: " + cliente.getSaldo());
    }
}