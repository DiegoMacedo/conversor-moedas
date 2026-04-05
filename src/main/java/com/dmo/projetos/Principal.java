package com.dmo.projetos;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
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


    public static void main(String[] args) {
        ArquivoService arquivoService = new ArquivoService();
        int opcao = -1;
        HISTORICO.addAll(arquivoService.carregarHistorico());
        while (opcao != 0) {
            exibirMenu();
            try {
                opcao = Integer.parseInt(LEITURA.nextLine());
                switch (opcao) {
                    case 1 -> processarConsulta("USD-BRL", "USDBRL");
                    case 2 -> processarConsulta("EUR-BRL", "EURBRL");
                    case 3 -> processarConsulta("BTC-BRL", "BTCBRL");
                    case 4 -> exibiHistorico();
                    case 0 -> arquivoService.salvarHistorico(HISTORICO);
                    default -> System.out.println("Opção inválida!");

                }
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n=== CONVERSOR DE MOEDAS ===");
        System.out.println("1 - Dólar -> Real");
        System.out.println("2 - Euro -> Real");
        System.out.println("3 - Bitcoin -> Real");
        System.out.println("4 - Ver Histórico");
        System.out.println("0 - Sair");
        System.out.println("Escolha uma opção: ");
    }
    private static void processarConsulta(String par, String cahve) {
        try {
            Moeda m = SERVICE.buscaDados(par, cahve);
            m.setDataConsulta(LocalDateTime.now().format(FORMATADOR));
            HISTORICO.add(m);

            System.out.println("\nRESULTADO");
            System.out.println(m);
        } catch (Exception e) {
            System.err.println("Erro" + e.getMessage());
        }
    }
    public static void exibiHistorico() {
        System.out.println("\n === HISTÓRICO DE CONSULTAS ===");
        if (HISTORICO.isEmpty()) {
            System.out.println("Nenhuma consulta realizada ainda.");
        } else {
            HISTORICO.forEach(System.out::println);
        }
    }
}
