package com.dmo.projetos;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;


public class ConsultaApiService {
    //O cliente HTTP é fixo para toda a classe
    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public Moeda buscaDados(String parMoedas, String chaveJson) {
        String endereco = "https://economia.awesomeapi.com.br/last/" + parMoedas;
        try {
            //Requisição -> Navega até o endereço
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(endereco))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            //Tradução o Json
            JsonObject jsonCompleto = JsonParser.parseString(response.body()).getAsJsonObject();
            JsonObject dadosDaMoeda = jsonCompleto.getAsJsonObject(chaveJson);

            return gson.fromJson(dadosDaMoeda, Moeda.class);
        } catch (Exception e) {
            throw new RuntimeException("Não foi possível obter os dados da moeda: " + e.getMessage());
        }
    }
}

