package br.com.hotel.infra.strategy;

import br.com.hotel.domain.IQuartoStrategy;

// OCP NA PRÁTICA: adicionamos Chalé sem tocar em nenhuma outra classe existente!
public class QuartoChaleStrategy implements IQuartoStrategy {
    @Override
    public String getNomeQuarto() { return "Chalé"; }

    @Override
    public double calcularValor(int dias) {
        return dias * 350.0;
    }
}
