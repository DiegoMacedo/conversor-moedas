package com.dmo.projetos;

import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Principal {
    static void main() {
        String url = "https://economia.awesomeapi.com.br/last/USD-BRL";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            String jsonDaApi = response.body();
            System.out.println("JSON bruto recebido: " + jsonDaApi);

            Gson gson = new Gson();
            RespostaAPI resposta = gson.fromJson(jsonDaApi, RespostaAPI.class);

            Moeda dolar = resposta.getUSDBRL();

            System.out.println("\n---- DADOS PROCESSADOS ---");
            System.out.println("Moeda: " + dolar.getName());
            System.out.println("Valor de compra agora: R$ " + dolar.getValorConvertido());
        } catch (Exception e) {
            System.out.println("Ops! Erro ao tentar conectar com a API: " + e.getMessage());
        }
    }
}
