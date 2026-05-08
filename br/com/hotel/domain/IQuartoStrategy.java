package br.com.hotel.domain;

// ISP RESPEITADO: interface enxuta com apenas o que toda estratégia de quarto precisa
// DIP RESPEITADO: o Service dependerá desta abstração, não de implementações concretas
public interface IQuartoStrategy {
    String getNomeQuarto();
    double calcularValor(int dias);
}
