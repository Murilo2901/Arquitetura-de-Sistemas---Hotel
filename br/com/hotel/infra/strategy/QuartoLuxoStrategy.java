package br.com.hotel.infra.strategy;

import br.com.hotel.domain.IQuartoStrategy;

public class QuartoLuxoStrategy implements IQuartoStrategy {
    @Override
    public String getNomeQuarto() { return "Luxo"; }

    @Override
    public double calcularValor(int dias) {
        return dias * 280.0;
    }
}
