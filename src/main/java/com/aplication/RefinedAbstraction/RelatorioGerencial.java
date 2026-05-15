package com.aplication.RefinedAbstraction;

import com.aplication.Documento;
import com.aplication.GeradorDeArquivo;

import java.util.ArrayList;
import java.util.List;

public class RelatorioGerencial implements Documento {
    private String titulo;
    private String periodo;
    private String autor;
    private String conclusao;
    private List<SetorResultado> resultadosSetores;
    private GeradorDeArquivo geradorDeArquivo;

    public RelatorioGerencial(String titulo, String periodo, String autor, String conclusao, GeradorDeArquivo geradorDeArquivo) {
        this.titulo = titulo;
        this.periodo = periodo;
        this.autor = autor;
        this.conclusao = conclusao;
        this.geradorDeArquivo = geradorDeArquivo;
        this.resultadosSetores = new ArrayList<>();
    }

    public void adicionarResultadoSetor(String nomeSetor, double faturamento, double custo) {
        this.resultadosSetores.add(new SetorResultado(nomeSetor, faturamento, custo));
    }

    @Override
    public void geraArquivo() {
        StringBuilder sb = new StringBuilder();
        double faturamentoTotal = 0;
        double custoTotal = 0;

        sb.append("==================================================\n");
        sb.append("               RELATÓRIO GERENCIAL                \n");
        sb.append("==================================================\n");
        sb.append("TÍTULO:   ").append(titulo).append("\n");
        sb.append("PERÍODO:  ").append(periodo).append("\n");
        sb.append("AUTOR:    ").append(autor).append("\n");
        sb.append("--------------------------------------------------\n");
        sb.append(String.format("%-15s %-15s %-15s\n", "SETOR", "FATURAMENTO", "CUSTO"));
        sb.append("--------------------------------------------------\n");

        for (SetorResultado setor : resultadosSetores) {
            sb.append(String.format("%-15s R$ %-12.2f R$ %-12.2f\n",
                    setor.nomeSetor, setor.faturamento, setor.custo));
            faturamentoTotal += setor.faturamento;
            custoTotal += setor.custo;
        }

        double lucroLiquido = faturamentoTotal - custoTotal;

        sb.append("--------------------------------------------------\n");
        sb.append("                     RESUMO                       \n");
        sb.append("--------------------------------------------------\n");
        sb.append(String.format("FATURAMENTO TOTAL: R$ %.2f\n", faturamentoTotal));
        sb.append(String.format("CUSTO TOTAL:       R$ %.2f\n", custoTotal));
        sb.append(String.format("LUCRO LÍQUIDO:     R$ %.2f\n", lucroLiquido));
        sb.append("--------------------------------------------------\n");
        sb.append("PARECER CONCLUSIVO:\n").append(conclusao).append("\n");
        sb.append("==================================================");

        geradorDeArquivo.gera(sb.toString());
    }

    private static class SetorResultado {
        private String nomeSetor;
        private double faturamento;
        private double custo;

        public SetorResultado(String nomeSetor, double faturamento, double custo) {
            this.nomeSetor = nomeSetor;
            this.faturamento = faturamento;
            this.custo = custo;
        }
    }
}