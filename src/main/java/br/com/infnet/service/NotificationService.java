package br.com.infnet.service;

import br.com.infnet.domain.Client;

public interface NotificationService {
    void sendConfirmation(Client client, String message);
}
