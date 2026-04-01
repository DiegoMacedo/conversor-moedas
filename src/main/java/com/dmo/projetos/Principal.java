package com.dmo.projetos;

import com.google.gson.Gson;

public class Principal {
    static void main() {
        Moeda moeda = new Moeda("Dólar", 5.65);
        Gson gson = new Gson();

        String json = gson.toJson(moeda);

        System.out.println("Objeto Java convertido para JSON "+ json);

    }
}
