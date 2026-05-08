package br.com.hotel.infra.strategy;

import br.com.hotel.domain.IQuartoStrategy;

public class QuartoDeluxeStrategy implements IQuartoStrategy {
    @Override
    public String getNomeQuarto() { return "Deluxe"; }

    @Override
    public double calcularValor(int dias) {
        return dias * 280.0;
    }
}
