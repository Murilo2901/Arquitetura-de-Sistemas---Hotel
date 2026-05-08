package br.com.hotel.domain;

import java.util.List;

// DIP: Service depende desta abstração, nunca da implementação concreta
public interface IReservaRepository {
    void salvar(Reserva reserva);
    void remover(String nomeCliente);
    List<Reserva> listarTodas();
}
