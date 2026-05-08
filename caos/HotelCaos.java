// ============================================================
// O CAOS - Tudo em uma única classe (Deus Objeto / God Class)
// ============================================================
// SRP VIOLADO: Esta classe faz reserva, cancela, calcula preço,
//              persiste, notifica e gera relatório — responsabilidades demais.
//
// OCP VIOLADO: Para adicionar novo tipo de quarto (ex: Chalé),
//              é obrigatório editar esta classe e mexer no if/else.
//
// LSP VIOLADO: O método reservar() se comporta de forma completamente
//              diferente dependendo do tipo — não é substituível de forma segura.
//
// ISP VIOLADO: A classe expõe métodos que não fazem sentido juntos
//              (ex: cancelar + gerar relatório + notificar no mesmo lugar).
//
// DIP VIOLADO: Alto nível (regra de negócio) depende diretamente de
//              detalhes de infraestrutura (ArrayList, String de email hardcoded).
// ============================================================

import java.util.ArrayList;
import java.util.Scanner;

public class HotelCaos {

    // DIP VIOLADO: infraestrutura hardcoded dentro da regra de negócio
    private ArrayList<String> bancoDeDados = new ArrayList<>();
    private String emailServidor = "smtp.hotel.com";

    // SRP + OCP VIOLADOS: um único método faz tudo e usa if/else para tipo de quarto
    public void processarReserva(String tipoQuarto, String nomeCliente, int dias) {

        double preco = 0;

        // OCP VIOLADO: para adicionar novos quartos precisa editar este bloco
        if (tipoQuarto.equals("PADRÃO")) {

            preco = dias * 150.0;

            System.out.println("Quarto Padrão reservado.");
            System.out.println("Limpeza básica agendada.");

        } else if (tipoQuarto.equals("LUXO")) {

            preco = dias * 280.0;

            System.out.println("Quarto Luxo reservado.");
            System.out.println("Limpeza premium agendada.");
            System.out.println("Frigobar reabastecido.");

        } else if (tipoQuarto.equals("SUITE")) {

            preco = dias * 500.0;

            System.out.println("Suite Presidential reservada.");

            // LSP VIOLADO: comportamento totalmente diferente
            System.out.println("Mordomo designado.");
            System.out.println("Flores e champagne no quarto.");

        } else if (tipoQuarto.equals("CHALE")) {

            preco = dias * 350.0;

            System.out.println("Chalé reservado.");
            System.out.println("Trilha ecológica agendada.");

        } else {

            System.out.println("Tipo de quarto inválido.");
            return;
        }

        // SRP + DIP VIOLADOS: persistência misturada com regra de negócio
        String registro = "Cliente: " + nomeCliente
                + " | Quarto: " + tipoQuarto
                + " | Dias: " + dias
                + " | Total: R$" + preco;

        bancoDeDados.add(registro);

        System.out.println("[DB] Salvo diretamente: " + registro);

        // SRP + DIP VIOLADOS: envio de email hardcoded
        System.out.println("[EMAIL via " + emailServidor + "] Para: "
                + nomeCliente
                + " — Reserva confirmada! Total: R$"
                + preco);

        // SRP VIOLADO: relatório no mesmo método
        System.out.println("[RELATÓRIO] Total de reservas: "
                + bancoDeDados.size());
    }

    // SRP VIOLADO: cancelamento na mesma classe
    public void cancelarReserva(String nomeCliente) {

        bancoDeDados.removeIf(r -> r.contains(nomeCliente));

        // DIP VIOLADO: SMS hardcoded
        System.out.println("[SMS hardcoded] Para: "
                + nomeCliente
                + " — Reserva cancelada.");
    }

    // SRP VIOLADO: listagem também aqui
    public void listarReservas() {

        System.out.println("\n=== RESERVAS ===");

        if (bancoDeDados.isEmpty()) {
            System.out.println("Nenhuma reserva.");
            return;
        }

        for (String r : bancoDeDados) {
            System.out.println(r);
        }
    }

    // SRP VIOLADO: menu também na mesma classe
    public static void main(String[] args) {

        HotelCaos hotel = new HotelCaos();

        Scanner scanner = new Scanner(System.in);

        int opcao = -1;

        while (opcao != 0) {

            System.out.println("\n=== MENU ===");
            System.out.println("1 - Reservar");
            System.out.println("2 - Cancelar");
            System.out.println("3 - Listar");
            System.out.println("0 - Sair");

            System.out.print("Escolha: ");

            opcao = Integer.parseInt(scanner.nextLine());

            if (opcao == 1) {

                System.out.print("Nome: ");
                String nome = scanner.nextLine();

                System.out.print("Tipo (PADRÃO/LUXO/SUITE/CHALE): ");
                String tipo = scanner.nextLine().toUpperCase();

                System.out.print("Dias: ");
                int dias = Integer.parseInt(scanner.nextLine());

                hotel.processarReserva(tipo, nome, dias);

            } else if (opcao == 2) {

                System.out.print("Nome para cancelar: ");

                String nome = scanner.nextLine();

                hotel.cancelarReserva(nome);

            } else if (opcao == 3) {

                hotel.listarReservas();

            } else if (opcao == 0) {

                System.out.println("Sistema encerrado.");

            } else {

                System.out.println("Opção inválida.");
            }
        }

        scanner.close();
    }
}