package desafioenem.infra;

import java.io.IOException;

public class NotificadorEmail implements Notificador {

    @Override
    public void enviar(String email, String mensagem)
            throws IOException {
        if (email == null || !email.contains("@")) {
            throw new IOException("E-mail inválido.");
        }

        System.out.println(
                "E-mail enviado para " + email + ": " + mensagem
        );
    }
}
