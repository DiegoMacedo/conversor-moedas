package com.dmo.projetos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {
    private static final Scanner LEITURA = new Scanner(System.in);
    private static final List<Moeda> HISTORICO = new ArrayList<>();
    private static final ConsultaApiService SERVICE = new ConsultaApiService();
    private static final DateTimeFormatter FORMATADOR = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    public static final String RESET = "\u001B[0m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARELO = "\u001B[33m";
    public static final String CIANO = "\u001B[36m";
    public static final String NEGRITO = "\u001B[1m";
    public static final String VERMELHO = "\u001B[31m";

    public static void main(String[] args) {
        ArquivoService arquivoService = new ArquivoService();
        HISTORICO.addAll(arquivoService.carregarHistorico());

        int opcao = -1;
        while (opcao != 0) {
            exibirMenu();
            try {
                System.out.println(AMARELO + "-> Escolha: " + RESET);
                opcao = Integer.parseInt(LEITURA.nextLine());
                switch (opcao) {
                    case 1 -> processarConsulta("USD-BRL", "USDBRL");
                    case 2 -> processarConsulta("EUR-BRL", "EURBRL");
                    case 3 -> processarConsulta("BTC-BRL", "BTCBRL");
                    case 4 -> exibiHistorico();
                    case 0 -> {
                        System.out.println(CIANO + "\nSalvando dados e saindo..." + RESET);
                        arquivoService.salvarHistorico(HISTORICO);
                        break;
                    }
                    default -> System.out.println(VERMELHO + "Opção inválida!" + RESET);

                }
            } catch (NumberFormatException e) {
                System.out.println(VERMELHO + "Por favor, digite um número válido." + RESET);
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n" + NEGRITO + CIANO + "╔══════════════════════════════════════════╗");
        System.out.println("║       CONVERSOR DE MOEDAS v2.0           ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║  1 - Dólar -> Real (USD)                 ║");
        System.out.println("║  2 - Euro -> Real (EUR)                  ║");
        System.out.println("║  3 - Bitcoin -> Real (BTC)               ║");
        System.out.println("║  4 - Ver Histórico Completo              ║");
        System.out.println("║  0 - Sair e Salvar                       ║");
        System.out.println("╚══════════════════════════════════════════╝" + RESET);

    }

    private static void processarConsulta(String par, String chave) {
        try {
            Moeda m = SERVICE.buscaDados(par, chave);
            m.setDataConsulta(LocalDateTime.now().format(FORMATADOR));

            System.out.println("\n" + VERDE + "Dados obtidos com sucesso!" + RESET);
            System.out.println(NEGRITO + "Moeda: " + m.getName() + RESET);
            System.out.printf("Cotação atual: " + AMARELO + "R$ %.4f%n" + RESET, m.getValorConvertido());

            System.out.println("\nQuanto em REAIS (R$) você deseja simular? ");
            double valorReais = Double.parseDouble(LEITURA.nextLine());
            double resultado = valorReais / m.getValorConvertido();

            System.out.println(CIANO + "------------------------------------------");
            System.out.printf("R$ %.2f equivalem a " + VERDE + "%.6f units de %s%n" + RESET,
                    valorReais, resultado, m.getName().split("/")[0]);
            System.out.println(CIANO + "------------------------------------------" + RESET);

            HISTORICO.add(m);

        } catch (Exception e) {
            System.err.println(VERMELHO + "Erro na conexão: " + e.getMessage() + RESET);
        }
    }

    public static void exibiHistorico() {
        System.out.println("\n" + NEGRITO + AMARELO + "📊 RELATÓRIO DE CONSULTAS ANTERIORES" + RESET);
        if (HISTORICO.isEmpty()) {
            System.out.println(VERMELHO + "O histórico ainda está vazio." + RESET);
        } else {
            System.out.println(CIANO + String.format("%-25s | %-12s | %-20s", "MOEDA", "VALOR (R$)", "DATA/HORA") + RESET);
            System.out.println("---------------------------------------------------------------");
            for (Moeda m : HISTORICO) {
                System.out.printf("%-25s | %-12.4f | %-20s%n",
                        m.getName(), m.getValorConvertido(), m.getDataConsulta());
            }
        }
    }
}
