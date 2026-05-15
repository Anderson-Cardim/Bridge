package com.aplication.RefinedAbstraction;

import com.aplication.Documento;
import com.aplication.GeradorDeArquivo;

import java.util.ArrayList;
import java.util.List;

public class NotaFiscal implements Documento {

    private String numeroNota;
    private String cliente;
    private String cnpjEmissor;
    private List<ItemNF> itens;
    private GeradorDeArquivo geradorDeArquivo;

    public NotaFiscal(String numeroNota, String cliente, String cnpjEmissor, GeradorDeArquivo geradorDeArquivo) {
        this.numeroNota = numeroNota;
        this.cliente = cliente;
        this.itens = new ArrayList<>();
        this.cnpjEmissor = cnpjEmissor;
        this.geradorDeArquivo = geradorDeArquivo;
    }

    public void adicionarItem(String nome, int qtd, double precoUnitario) {
        this.itens.add(new ItemNF(nome, qtd, precoUnitario));
    }

    @Override
    public void geraArquivo() {
        StringBuilder json = new StringBuilder();

        json.append("{\n");
        json.append("  \"tipoDocumento\": \"Nota Fiscal\",\n");
        json.append("  \"numeroNota\": \"").append(numeroNota).append("\",\n");
        json.append("  \"cnpjEmissor\": \"").append(cnpjEmissor).append("\",\n");
        json.append("  \"cliente\": \"").append(cliente).append("\",\n");
        json.append("  \"itens\": [\n");

        double totalGeral = 0;
        for (int i = 0; i < itens.size(); i++) {
            ItemNF item = itens.get(i);
            double totalItem = item.qtd * item.precoUnitario;
            totalGeral += totalItem;

            json.append("    {\n");
            json.append("      \"nome\": \"").append(item.nome).append("\",\n");
            json.append("      \"quantidade\": ").append(item.qtd).append(",\n");
            json.append("      \"precoUnitario\": ").append(item.precoUnitario).append(",\n");
            json.append("      \"totalItem\": ").append(totalItem).append("\n");
            json.append("    }");

            if (i < itens.size() - 1) {
                json.append(",");
            }
            json.append("\n");
        }

        json.append("  ],\n");
        json.append("  \"totalGeral\": ").append(totalGeral).append("\n");
        json.append("}");

        geradorDeArquivo.gera(json.toString());
    }

    private static class ItemNF {
        private String nome;
        private int qtd;
        private double precoUnitario;

        public ItemNF(String nome, int qtd, double preco) {
            this.nome = nome;
            this.qtd = qtd;
            this.precoUnitario = preco;
        }
    }
}
