package br.com.hotel.infra.notification;

import br.com.hotel.domain.INotificacao;

// DIP: implementa abstração do domain — pode ser trocada por SMS, Push etc. sem alterar o Service
public class EmailNotification implements INotificacao {

    @Override
    public void notificar(String destinatario, String mensagem) {
        System.out.println("[EMAIL] Para: " + destinatario + " → " + mensagem);
    }
}
