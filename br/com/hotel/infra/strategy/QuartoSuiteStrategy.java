package br.com.hotel.infra.strategy;

import br.com.hotel.domain.IQuartoStrategy;

public class QuartoSuiteStrategy implements IQuartoStrategy {
    @Override
    public String getNomeQuarto() { return "Suite Presidential"; }

    @Override
    public double calcularValor(int dias) {
        return dias * 500.0;
    }
}
