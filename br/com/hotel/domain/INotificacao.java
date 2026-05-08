package br.com.hotel.domain;

// ISP RESPEITADO: interface separada apenas para notificações
// DIP RESPEITADO: Service usa esta abstração, não EmailNotification diretamente
public interface INotificacao {
    void notificar(String destinatario, String mensagem);
}
