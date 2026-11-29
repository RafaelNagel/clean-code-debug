package desafioenem.service;

import desafioenem.model.Conta;
import desafioenem.model.Transacao;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public class ValidadorFraude {

    public boolean identificarFraude(
            Conta conta,
            String paisOrigem,
            List<Transacao> historico) {

        LocalDateTime limite = LocalDateTime.now().minusHours(1);

        long transacoesRecentes = historico.stream()
                .filter(t -> t.getData().isAfter(limite))
                .count();

        boolean muitasTransacoes = transacoesRecentes > 3;

        boolean paisDiferente =
                !Objects.equals(conta.getPais(), paisOrigem);

        return muitasTransacoes || paisDiferente;
    }
}