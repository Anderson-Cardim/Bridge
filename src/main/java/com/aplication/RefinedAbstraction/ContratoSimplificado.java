package com.aplication.RefinedAbstraction;

import com.aplication.Documento;
import com.aplication.GeradorDeArquivo;

import java.util.ArrayList;
import java.util.List;

public class ContratoSimplificado implements Documento {
    private String contratante;
    private String contratado;
    private String objeto;
    private double valorTotal;
    private String condicaoPagamento;
    private String foroCidade;
    private List<String> clausulas;
    private GeradorDeArquivo geradorDeArquivo;

    public ContratoSimplificado(String contratante, String contratado, String objeto, double valorTotal,
                    String condicaoPagamento, String foroCidade, GeradorDeArquivo geradorDeArquivo) {
        this.contratante = contratante;
        this.contratado = contratado;
        this.objeto = objeto;
        this.valorTotal = valorTotal;
        this.condicaoPagamento = condicaoPagamento;
        this.foroCidade = foroCidade;
        this.geradorDeArquivo = geradorDeArquivo;
        this.clausulas = new ArrayList<>();
    }

    public void adicionarClausula(String textoClausula) {
        this.clausulas.add(textoClausula);
    }

    @Override
    public void geraArquivo() {
        StringBuilder sb = new StringBuilder();

        sb.append("==================================================================\n");
        sb.append("                 INSTRUMENTO DE CONTRATO SIMPLIFICADO             \n");
        sb.append("==================================================================\n\n");

        sb.append("CONTRATANTE: ").append(contratante).append("\n");
        sb.append("CONTRATADO:  ").append(contratado).append("\n\n");

        sb.append("------------------------------------------------------------------\n");
        sb.append("DO OBJETO:\n");
        sb.append("O presente contrato tem por objeto: ").append(objeto).append("\n");
        sb.append("------------------------------------------------------------------\n\n");

        sb.append("DAS CLÁUSULAS E OBRIGAÇÕES:\n");
        for (int i = 0; i < clausulas.size(); i++) {
            sb.append(String.format("Cláusula %dª - %s\n", (i + 1), clausulas.get(i)));
        }
        sb.append("\n------------------------------------------------------------------\n");

        sb.append(String.format("DO VALOR: O valor total deste acordo é de R$ %.2f\n", valorTotal));
        sb.append("FORMA DE PAGAMENTO: ").append(condicaoPagamento).append("\n");
        sb.append("DO FORO: Fica eleito o foro da comarca de ").append(foroCidade).append("/BA para dirimir dúvidas.\n\n");

        sb.append("E, por estarem justos e acordados, assinam o presente documento.\n\n");
        sb.append("___________________________          ___________________________\n");
        sb.append("        CONTRATANTE                             CONTRATADO\n");
        sb.append("==================================================================");

        geradorDeArquivo.gera(sb.toString());
    }
}
