package desafioenem.infra;

import java.io.IOException;

public class AuditoriaConsole implements Auditoria {

    @Override
    public void registrar(String mensagem) throws IOException {
        System.out.println("[AUDITORIA] " + mensagem);
    }
}
