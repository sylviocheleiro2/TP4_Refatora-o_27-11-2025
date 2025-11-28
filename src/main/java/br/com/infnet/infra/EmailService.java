package br.com.infnet.infra;

import br.com.infnet.domain.Client;
import br.com.infnet.service.NotificationService;

public class EmailService implements NotificationService {
    @Override
    public void sendConfirmation(Client client, String message) {
        System.out.println("Enviando e-mail para " + client.getEmail() + ": " + message);
    }
}
