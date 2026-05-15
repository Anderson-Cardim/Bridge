package com.aplication.RefinedAbstraction;

import com.aplication.Documento;
import com.aplication.GeradorDeArquivo;

import java.util.ArrayList;
import java.util.List;

public class PropostaComercial implements Documento {
    private String cliente;
    private String objetoProjeto;
    private String prazoTotal;
    private int validadeDias;
    private List<FaseProjeto> fases;
    private GeradorDeArquivo geradorDeArquivo;

    public PropostaComercial(String cliente, String objetoProjeto, String prazoTotal, int validadeDias, GeradorDeArquivo geradorDeArquivo) {
        this.geradorDeArquivo = geradorDeArquivo;
        this.cliente = cliente;
        this.objetoProjeto = objetoProjeto;
        this.prazoTotal = prazoTotal;
        this.validadeDias = validadeDias;
        this.fases = new ArrayList<>();
    }

    public void adicionarFase(String nomeFase, String entregavel, double investimento) {
        this.fases.add(new FaseProjeto(nomeFase, entregavel, investimento));
    }

    @Override
    public void geraArquivo() {
        StringBuilder sb = new StringBuilder();
        double investimentoTotal = 0;

        sb.append("==================================================================\n");
        sb.append("                       PROPOSTA COMERCIAL                         \n");
        sb.append("==================================================================\n");
        sb.append("CLIENTE:        ").append(cliente).append("\n");
        sb.append("PROJETO:        ").append(objetoProjeto).append("\n");
        sb.append("PRAZO ESTIMADO: ").append(prazoTotal).append("\n");
        sb.append("VALIDADE:       ").append(validadeDias).append(" dias a partir desta data.\n");
        sb.append("------------------------------------------------------------------\n");
        sb.append(String.format("%-15s %-35s %-15s\n", "FASE", "ENTREGÁVEL PRINCIPAL", "INVESTIMENTO"));
        sb.append("------------------------------------------------------------------\n");

        for (FaseProjeto fase : fases) {
            sb.append(String.format("%-15s %-35s R$ %-12.2f\n",
                    fase.nomeFase, fase.entregavel, fase.investimento));
            investimentoTotal += fase.investimento;
        }

        sb.append("------------------------------------------------------------------\n");
        sb.append(String.format("INVESTIMENTO TOTAL DO PROJETO: R$ %.2f\n", investimentoTotal));
        sb.append("------------------------------------------------------------------\n");
        sb.append("TERMOS DE ACEITE:\n");
        sb.append("Para aprovação desta proposta, responda formalmente a este documento.\n");
        sb.append("O início dos trabalhos está condicionado à assinatura do contrato.\n");
        sb.append("==================================================================");

        geradorDeArquivo.gera(sb.toString());
    }

    private static class FaseProjeto {
        private String nomeFase;
        private String entregavel;
        private double investimento;

        public FaseProjeto(String nomeFase, String entregavel, double investimento) {
            this.nomeFase = nomeFase;
            this.entregavel = entregavel;
            this.investimento = investimento;
        }
    }
}
