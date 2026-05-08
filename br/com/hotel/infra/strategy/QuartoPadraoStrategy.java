package br.com.hotel.infra.strategy;

import br.com.hotel.domain.IQuartoStrategy;

// OCP RESPEITADO: para adicionar novo tipo de quarto, basta criar nova classe aqui
// LSP RESPEITADO: qualquer estratégia pode substituir IQuartoStrategy sem quebrar o sistema

public class QuartoPadraoStrategy implements IQuartoStrategy {
    @Override
    public String getNomeQuarto() { return "Padrão"; }

    @Override
    public double calcularValor(int dias) {
        return dias * 150.0;
    }
}
