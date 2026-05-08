package br.com.hotel;

import br.com.hotel.domain.IQuartoStrategy;
import br.com.hotel.infra.notification.EmailNotification;
import br.com.hotel.infra.persistence.ReservaMemoriaRepository;
import br.com.hotel.infra.strategy.*;
import br.com.hotel.service.ReservaService;

import java.util.Scanner;

// ============================================================
// CLASSE MAIN — Ponto de entrada da aplicação
// Aqui ocorre a Injeção de Dependência manual (Composition Root)
// O Main é o ÚNICO lugar que conhece as implementações concretas
// ============================================================
public class Main {

    public static void main(String[] args) {
        // --- Injeção de Dependência Manual ---
        ReservaMemoriaRepository repository   = new ReservaMemoriaRepository();
        EmailNotification        notificacao  = new EmailNotification();
        ReservaService           service      = new ReservaService(repository, notificacao);

        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║     BEM-VINDO AO HOTEL SOLID★        ║");
        System.out.println("╚══════════════════════════════════════╝");

        while (opcao != 0) {
            System.out.println("\n========== MENU PRINCIPAL ==========");
            System.out.println(" 1 - Realizar Reserva");
            System.out.println(" 2 - Cancelar Reserva");
            System.out.println(" 3 - Listar Reservas");
            System.out.println(" 0 - Sair");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[ERRO] Digite um número válido.");
                continue;
            }

            switch (opcao) {
                case 1 -> realizarReserva(service, scanner);
                case 2 -> cancelarReserva(service, scanner);
                case 3 -> service.listarReservas();
                case 0 -> System.out.println("Até logo! Obrigado por usar o Hotel SOLID★");
                default -> System.out.println("[ERRO] Opção inválida.");
            }
        }

        scanner.close();
    }

    private static void realizarReserva(ReservaService service, Scanner scanner) {
        System.out.print("Nome do cliente: ");
        String nome = scanner.nextLine().trim();

        System.out.print("Quantidade de dias: ");
        int dias;
        try {
            dias = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("[ERRO] Número de dias inválido.");
            return;
        }

        System.out.println("\nEscolha o tipo de quarto:");
        System.out.println(" 1 - Standard       (R$ 150,00/dia)");
        System.out.println(" 2 - Deluxe          (R$ 280,00/dia)");
        System.out.println(" 3 - Suite Presidential (R$ 500,00/dia)");
        System.out.println(" 4 - Chalé           (R$ 350,00/dia)");
        System.out.print("Tipo: ");

        IQuartoStrategy estrategia;
        try {
            int tipo = Integer.parseInt(scanner.nextLine().trim());
            // Strategy em ação: escolha da estratégia em tempo de execução
            estrategia = switch (tipo) {
                case 1 -> new QuartoStandardStrategy();
                case 2 -> new QuartoDeluxeStrategy();
                case 3 -> new QuartoSuiteStrategy();
                case 4 -> new QuartoChaleStrategy();
                default -> {
                    System.out.println("[ERRO] Tipo de quarto inválido.");
                    yield null;
                }
            };
        } catch (NumberFormatException e) {
            System.out.println("[ERRO] Entrada inválida.");
            return;
        }

        if (estrategia != null) {
            service.realizarReserva(nome, dias, estrategia);
        }
    }

    private static void cancelarReserva(ReservaService service, Scanner scanner) {
        System.out.print("Nome do cliente para cancelar: ");
        String nome = scanner.nextLine().trim();
        service.cancelarReserva(nome);
    }
}
