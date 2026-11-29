package desafioenem.infra;

import java.io.IOException;

public interface Notificador {
    void enviar(String email, String mensagem) throws IOException;
}
