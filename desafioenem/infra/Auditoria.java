package desafioenem.infra;

import java.io.IOException;

public interface Auditoria {
    void registrar(String mensagem) throws IOException;
}
