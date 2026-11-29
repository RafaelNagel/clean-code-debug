package desafioenem.service;

import desafioenem.infra.Auditoria;
import desafioenem.infra.Notificador;
import desafioenem.model.Conta;
import desafioenem.model.MeioPagamento;
import desafioenem.model.Transacao;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class TransacaoService {

    private final CalculadoraPagamento calculadora;
    private final ValidadorFraude validador;
    private final CashbackService cashbackService;
    private final Auditoria auditoria;
    private final Notificador notificador;

    public TransacaoService(
            CalculadoraPagamento calculadora,
            ValidadorFraude validador,
            CashbackService cashbackService,
            Auditoria auditoria,
            Notificador notificador) {

        this.calculadora = calculadora;
        this.validador = validador;
        this.cashbackService = cashbackService;
        this.auditoria = auditoria;
        this.notificador = notificador;
    }

    public int processar(
            Conta conta,
            BigDecimal valor,
            MeioPagamento meio,
            String paisOrigem,
            List<Transacao> historico,
            boolean notificacao) throws IOException {

        if (conta == null || valor == null ||
                meio == null || historico == null ||
                paisOrigem == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            return 4;
        }

        if (!conta.isAtiva() || conta.isBloqueada()) {
            return 4;
        }

        if (validador.identificarFraude(
                conta, paisOrigem, historico)) {

            conta.bloquear();

            auditoria.registrar(
                    "Conta " + conta.getId() +
                            " bloqueada por suspeita de fraude."
            );

            return 3;
        }

        BigDecimal total = calculadora.calcular(valor, meio);

        total = cashbackService.aplicar(
                conta, total, historico.size()
        );

        if (conta.getSaldo().compareTo(total) < 0) {
            return 2;
        }

        conta.debitar(total);

        historico.add(
                new Transacao(total, LocalDateTime.now())
        );

        if (notificacao) {
            notificador.enviar(
                    conta.getEmail(),
                    "Transação de " + total + " aprovada."
            );
        }

        return 1;
    }
}