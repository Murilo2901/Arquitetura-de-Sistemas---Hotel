package br.com.hotel.service;

import br.com.hotel.domain.INotificacao;
import br.com.hotel.domain.IQuartoStrategy;
import br.com.hotel.domain.IReservaRepository;
import br.com.hotel.domain.Reserva;

import java.util.List;

// SRP: este service tem uma única responsabilidade — orquestrar a reserva
// DIP: recebe ABSTRAÇÕES pelo construtor, nunca instancia infra diretamente
public class ReservaService {

    private final IReservaRepository repository;
    private final INotificacao        notificacao;

    // Injeção de Dependência via construtor
    public ReservaService(IReservaRepository repository, INotificacao notificacao) {
        this.repository  = repository;
        this.notificacao = notificacao;
    }

    // OCP / Strategy: o Service não sabe qual tipo de quarto é — apenas chama a interface
    // LSP: qualquer IQuartoStrategy pode ser passada aqui sem quebrar nada
    public void realizarReserva(String nomeCliente, int dias, IQuartoStrategy estrategia) {
        double valor = estrategia.calcularValor(dias);
        Reserva reserva = new Reserva(nomeCliente, estrategia.getNomeQuarto(), dias, valor);

        repository.salvar(reserva);
        notificacao.notificar(nomeCliente,
                "Reserva confirmada! Quarto: " + estrategia.getNomeQuarto() +
                " | Dias: " + dias + " | Total: R$ " + String.format("%.2f", valor));
    }

    public void cancelarReserva(String nomeCliente) {
        repository.remover(nomeCliente);
        notificacao.notificar(nomeCliente, "Sua reserva foi cancelada com sucesso.");
    }

    public void listarReservas() {
        List<Reserva> lista = repository.listarTodas();
        if (lista.isEmpty()) {
            System.out.println("[INFO] Nenhuma reserva cadastrada.");
            return;
        }
        System.out.println("\n========== RESERVAS ATIVAS ==========");
        lista.forEach(System.out::println);
        System.out.println("=====================================");
    }
}
