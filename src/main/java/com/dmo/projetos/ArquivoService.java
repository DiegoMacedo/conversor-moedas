package com.dmo.projetos;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ArquivoService {
    public void salvarHistorico(List<Moeda> lista) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        try (FileWriter writer = new FileWriter("histórico_conversoes.json")) {
            gson.toJson(lista, writer);
            System.out.println("Histórico salvo com sucesso no arquivo!");

        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo: " + e.getMessage());
        }
    }

    public List<Moeda> carregarHistorico() {
        try (FileReader reader = new FileReader("histórico_conversoes.json")) {
            Type listType = new TypeToken<ArrayList<Moeda>>() {
            }.getType();
            List<Moeda> listaCarregada = new Gson().fromJson(reader, listType);

            return (listaCarregada != null) ? listaCarregada : new ArrayList<>();

        } catch (IOException e) {
            return new ArrayList<>();
        }
    }
}
