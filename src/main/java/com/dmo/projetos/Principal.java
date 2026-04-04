package com.dmo.projetos;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Principal {
    static void main() {
        Scanner leitura = new Scanner(System.in);

        System.out.println("==============================================");
        System.out.println("Bem-Vindo ao Conversor de Moedas!");
        System.out.println("Qual moeda você deseja cotar? ");
        System.out.println("1 - Dólar (USD)");
        System.out.println("2 - Euro (EUR)");
        System.out.println("3 - Bitcoin (BTC)");
        System.out.println("Digite a opção (1,2 ou 3): ");

        int opcao = leitura.nextInt();
        String codigoDaMoeda = "";
        String chaveJson = "";

        switch (opcao){
            case 1:
                codigoDaMoeda = "USD-BRL";
                chaveJson = "USDBRL";
                break;
            case 2:
                codigoDaMoeda = "EUR-BRL";
                chaveJson = "EURBRL";
                break;
            case 3:
                codigoDaMoeda = "BTC-BRL";
                chaveJson = "BTCBRL";
                break;
            default:
                System.out.println("Opção inválida! Encerrando o programa.");
                leitura.close();
                return;
        }
        String url = "https://economia.awesomeapi.com.br/last/" + codigoDaMoeda;

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            JsonObject jsonCompleto = JsonParser.parseString(response.body()).getAsJsonObject();

            JsonObject dadosDaMoeda = jsonCompleto.getAsJsonObject(chaveJson);

            Gson gson = new Gson();
            Moeda moedaConvertida = gson.fromJson(dadosDaMoeda, Moeda.class);

            System.out.println("\n--- RESULTADO DA BUSCA ---");
            System.out.println("Moeda: "+ moedaConvertida.getName());
            System.out.println("Valor atual: R$ "+ moedaConvertida.getValorConvertido());
            System.out.println("==================================");

        } catch (Exception e) {
            System.out.println("Ops! Ocorreu um erro na conexão: "+e.getMessage());
        }finally {
            leitura.close();
        }
    }
}
