package com.dmo.projetos;

public class Moeda {
    private String name;
    private String bid;

    public double getValorConvertido() {
        return Double.parseDouble(bid);
    }

    public String getName() {
        return name;
    }

}
