package desafioenem;

import desafioenem.model.*;
import desafioenem.service.*;
import desafioenem.infra.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {

        Auditoria auditoria = new AuditoriaConsole();
        Notificador notificador = new NotificadorEmail();

        CalculadoraPagamento calculadora =
                new CalculadoraPagamento();

        ValidadorFraude validador =
                new ValidadorFraude();

        CashbackService cashback =
                new CashbackService();

        TransacaoService service = new TransacaoService(
                calculadora,
                validador,
                cashback,
                auditoria,
                notificador
        );

        Conta conta = new Conta(
                "ACC-998",
                "cliente@email.com",
                "BR",
                "GOLD",
                new BigDecimal("1000.00")
        );

        List<Transacao> historico = new ArrayList<>();

        historico.add(new Transacao(
                new BigDecimal("50.00"),
                LocalDateTime.now().minusHours(5)
        ));

        historico.add(new Transacao(
                new BigDecimal("30.00"),
                LocalDateTime.now().minusHours(3)
        ));

        System.out.println("Saldo antes: " + conta.getSaldo());

        int resultado = service.processar(
                conta,
                new BigDecimal("100.00"),
                MeioPagamento.PIX,
                "BR",
                historico,
                true
        );

        System.out.println("Código retornado: " + resultado);
        System.out.println("Saldo depois: " + conta.getSaldo());
    }
}