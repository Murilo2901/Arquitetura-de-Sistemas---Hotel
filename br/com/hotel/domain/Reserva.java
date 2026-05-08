package br.com.hotel.domain;

public class Reserva {
    private String nomeCliente;
    private String tipoQuarto;
    private int dias;
    private double valorTotal;

    public Reserva(String nomeCliente, String tipoQuarto, int dias, double valorTotal) {
        this.nomeCliente = nomeCliente;
        this.tipoQuarto  = tipoQuarto;
        this.dias        = dias;
        this.valorTotal  = valorTotal;
    }

    public String getNomeCliente() { return nomeCliente; }
    public String getTipoQuarto()  { return tipoQuarto; }
    public int    getDias()        { return dias; }
    public double getValorTotal()  { return valorTotal; }

    @Override
    public String toString() {
        return String.format("Cliente: %-20s | Quarto: %-10s | Dias: %d | Total: R$ %.2f",
                nomeCliente, tipoQuarto, dias, valorTotal);
    }
}
