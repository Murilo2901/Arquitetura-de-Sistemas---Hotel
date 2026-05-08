package br.com.hotel.infra.persistence;

import br.com.hotel.domain.IReservaRepository;
import br.com.hotel.domain.Reserva;

import java.util.ArrayList;
import java.util.List;

// DIP: implementa a interface do domain — o Service nunca enxerga esta classe diretamente
public class ReservaMemoriaRepository implements IReservaRepository {

    private final List<Reserva> reservas = new ArrayList<>();

    @Override
    public void salvar(Reserva reserva) {
        reservas.add(reserva);
        System.out.println("[DB] Reserva salva com sucesso: " + reserva);
    }

    @Override
    public void remover(String nomeCliente) {
        boolean removido = reservas.removeIf(r -> r.getNomeCliente().equalsIgnoreCase(nomeCliente));
        if (removido) System.out.println("[DB] Reserva de '" + nomeCliente + "' removida.");
        else          System.out.println("[DB] Nenhuma reserva encontrada para '" + nomeCliente + "'.");
    }

    @Override
    public List<Reserva> listarTodas() {
        return new ArrayList<>(reservas);
    }
}
