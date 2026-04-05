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
    private static String codigoDaMoeda = "";
    private static String chaveJson = "";
    private static final HttpClient HTTP_CLIENT = HttpClient.newHttpClient();
    private static final List<Moeda> HISTORICO = new ArrayList<>();
    private static Moeda moeda = new Moeda();


    public static void main(String[] args) {

        int opcao = 0;
        do {
            System.out.println("==============================================");
            System.out.println("Bem-Vindo ao Conversor de Moedas!");
            System.out.println("Qual moeda você deseja cotar? ");
            System.out.println("1 - Dólar (USD)");
            System.out.println("2 - Euro (EUR)");
            System.out.println("3 - Bitcoin (BTC)");
            System.out.println("4 - Histórico");
            System.out.println("0 - Sair");
            System.out.println("Digite a opção (1,2 ou 3): ");

            opcao = Integer.parseInt(LEITURA.nextLine());

            switch (opcao) {
                case 1:
                    codigoDaMoeda = "USD-BRL";
                    chaveJson = "USDBRL";
                    bucarCotacao();
                    break;
                case 2:
                    codigoDaMoeda = "EUR-BRL";
                    chaveJson = "EURBRL";
                    bucarCotacao();
                    break;
                case 3:
                    codigoDaMoeda = "BTC-BRL";
                    chaveJson = "BTCBRL";
                    bucarCotacao();
                    break;
                case 4:
                    consultaHistorico();
                    break;
                case 0:
                    System.out.println("Saindo do programa");
                    break;
                default:
                    System.err.println("Opção inválida!");
                    break;
            }
        } while (opcao != 0);
    }

    public static void bucarCotacao() {
        try {
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(getUrl())).build();
            HttpResponse<String> response = HTTP_CLIENT.send(request, HttpResponse.BodyHandlers.ofString());

            JsonObject jsonCompleto = JsonParser.parseString(response.body()).getAsJsonObject();

            JsonObject dadosDaMoeda = jsonCompleto.getAsJsonObject(chaveJson);

            Gson gson = new Gson();
            Moeda moedaConvertida = gson.fromJson(dadosDaMoeda, Moeda.class);
            LocalDateTime dataDaConsulta = LocalDateTime.now();
            DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            String dataFormatada = dataDaConsulta.format(formatador);
            moeda.setDataConsulta(dataFormatada);
            HISTORICO.add(moedaConvertida);

            System.out.println("\n--- RESULTADO DA BUSCA ---");
            System.out.println("Moeda: " + moedaConvertida.getName());
            System.out.println("Valor atual: R$ " + moedaConvertida.getValorConvertido());
            System.out.println("Data da Consulta: " +moeda.getDataConsulta());
            System.out.println("==================================");

        } catch (Exception e) {
            System.out.println("Ops! Ocorreu um erro na conexão: " + e.getMessage());
        }
    }

    public static void consultaHistorico() {
        if (HISTORICO.isEmpty()) {
            System.out.println("Histórico vazio. Faça uma consulta primeiro!");
        }
        for (Moeda moeda : HISTORICO) {
            System.out.printf("Histórico -> Moeda: %s, Valor: R$ %s%n Data da Consulta: %s", moeda.getName(), moeda.getValorConvertido(), moeda.getDataConsulta());
        }
    }

    public static String getUrl() {
        return "https://economia.awesomeapi.com.br/last/" + codigoDaMoeda;
    }
}
