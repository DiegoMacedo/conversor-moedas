package com.dmo.projetos;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ArquivoService {
    public void salvarHistorico(List<Moeda> lista){
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        try(FileWriter writer = new FileWriter("histórico_conversoes.json")){
            gson.toJson(lista, writer);
            System.out.println("Histórico salvo com sucesso no arquivo!");

        }catch (IOException e){
            System.out.println("Erro ao salvar o arquivo: " + e.getMessage());
        }
    }
}
