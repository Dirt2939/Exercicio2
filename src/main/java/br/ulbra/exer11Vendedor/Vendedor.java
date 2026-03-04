package br.ulbra.exer11Vendedor;

import java.text.DecimalFormat;

public class Vendedor {

    private String nome;
    private double meta;
    private double totalVendas;

    public Vendedor() {
    }

    public Vendedor(String nome, double meta, double totalVendas) {
        this.nome = nome;
        this.meta = meta;
        this.totalVendas = totalVendas;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getMeta() {
        return meta;
    }

    public void setMeta(double meta) {
        this.meta = meta;
    }

    public double getTotalVendas() {
        return totalVendas;
    }

    public void setTotalVendas(double totalVendas) {
        this.totalVendas = totalVendas;
    }

    public double calcularComissao(double totalVendas) {

        double percentualAtingido = (totalVendas / meta) * 100;

        if (percentualAtingido < 50) {
            return totalVendas * 0.01;
        }
        else if (percentualAtingido >= 50 && percentualAtingido <= 70) {
            return totalVendas * 0.025;
        }
        else if (percentualAtingido > 70 && percentualAtingido <= 100) {
            return totalVendas * 0.035;
        }

        return totalVendas * 0.05;
    }

    @Override
    public String toString() {

        DecimalFormat df = new DecimalFormat("0.00");

        return String.format(
                "Nome: %s\nMeta: R$ %s\nComissão: R$ %s",
                nome,
                df.format(meta),
                df.format(calcularComissao(getTotalVendas()))
        );
    }
}