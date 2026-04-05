package com.dmo.projetos;

public class Moeda {
    private String name;
    private String bid;
    private String dataConsulta;

    public double getValorConvertido() {
        return Double.parseDouble(bid);
    }

    public String getName() {
        return name;
    }

    public String getDataConsulta() {
        return dataConsulta;
    }

    public void setDataConsulta(String dataConsulta) {
        this.dataConsulta = dataConsulta;
    }

    @Override
    public String toString() {
        return String.format("Moeda: %s | Valor: R$ %.2f | Data: %s", name, getValorConvertido(), dataConsulta);
    }
}