package com.aplication;

import com.aplication.ConcreteImplementor.GeradorHTML;
import com.aplication.ConcreteImplementor.GeradorJSON;
import com.aplication.ConcreteImplementor.GeradorPDF;
import com.aplication.ConcreteImplementor.GeradorTXT;
import com.aplication.RefinedAbstraction.ContratoSimplificado;
import com.aplication.RefinedAbstraction.NotaFiscal;
import com.aplication.RefinedAbstraction.PropostaComercial;
import com.aplication.RefinedAbstraction.RelatorioGerencial;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("============================================");
        System.out.println("      SISTEMA GERADOR DE DOCUMENTOS v1.0    ");
        System.out.println("============================================\n");

        System.out.println("Qual tipo de documento você deseja criar?");
        System.out.println("1 - Nota Fiscal");
        System.out.println("2 - Relatório Gerencial");
        System.out.println("3 - Proposta Comercial");
        System.out.println("4 - Contrato Simplificado");
        System.out.print("Escolha uma opção (1-4): ");
        int opcaoDocumento = scanner.nextInt();
        scanner.nextLine();
        System.out.println();

        System.out.println("Em qual formato você deseja gerar o arquivo?");
        System.out.println("1 - TXT Puro");
        System.out.println("2 - HTML (Layout Web)");
        System.out.println("3 - PDF (Documento Oficial)");
        System.out.println("4 - JSON (Dados Estruturados)");
        System.out.print("Escolha uma opção (1-4): ");
        int opcaoFormato = scanner.nextInt();
        scanner.nextLine();

        GeradorDeArquivo geradorEscolhido = null;
        switch (opcaoFormato) {
            case 1 -> geradorEscolhido = new GeradorTXT();
            case 2 -> geradorEscolhido = new GeradorHTML();
            case 3 -> geradorEscolhido = new GeradorPDF();
            case 4 -> geradorEscolhido = new GeradorJSON();
            default -> {
                System.out.println(" Opção inválida! Usando TXT por padrão.");
                geradorEscolhido = new GeradorTXT();
            }
        }
        System.out.println();

        Documento documento = null;

        switch (opcaoDocumento) {
            case 1 -> {
                System.out.println("---[ Dados da Nota Fiscal ]---");
                System.out.print("Número da Nota: ");
                String numero = scanner.nextLine();
                System.out.print("Nome do Cliente: ");
                String cliente = scanner.nextLine();
                System.out.print("CNPJ do Emissor: ");
                String cnpj = scanner.nextLine();

                NotaFiscal nf = new NotaFiscal(numero, cliente, cnpj, geradorEscolhido);

                System.out.print("Quantos itens deseja adicionar? ");
                int qtdItens = scanner.nextInt();
                scanner.nextLine();

                for (int i = 1; i <= qtdItens; i++) {
                    System.out.println("\nItem #" + i);
                    System.out.print("Nome do produto: ");
                    String nomeProd = scanner.nextLine();
                    System.out.print("Quantidade: ");
                    int qtd = scanner.nextInt();
                    System.out.print("Preço Unitário: ");
                    double preco = scanner.nextDouble();
                    scanner.nextLine();
                    nf.adicionarItem(nomeProd, qtd, preco);
                }

                documento = nf;
            }
            case 2 -> {
                System.out.println("---[ Dados do Relatório Gerencial ]---");
                System.out.print("Título do Relatório: ");
                String titulo = scanner.nextLine();
                System.out.print("Período (ex: Janeiro/2026): ");
                String periodo = scanner.nextLine();
                System.out.print("Autor/Diretor: ");
                String autor = scanner.nextLine();
                System.out.print("Parecer/Conclusão: ");
                String conclusao = scanner.nextLine();

                RelatorioGerencial rel = new RelatorioGerencial(titulo, periodo, autor, conclusao, geradorEscolhido);

                System.out.print("Deseja lançar resultados de quantos setores? ");
                int qtdSetores = scanner.nextInt();
                scanner.nextLine();

                for (int i = 1; i <= qtdSetores; i++) {
                    System.out.println("\nSetor #" + i);
                    System.out.print("Nome do Setor: ");
                    String nomeSetor = scanner.nextLine();
                    System.out.print("Faturamento: ");
                    double fat = scanner.nextDouble();
                    System.out.print("Custo Operacional: ");
                    double custo = scanner.nextDouble();
                    scanner.nextLine();
                    rel.adicionarResultadoSetor(nomeSetor, fat, custo);
                }
                documento = rel;
            }
            case 3 -> {
                System.out.println("---[ Dados da Proposta Comercial ]---");
                System.out.print("Nome do Cliente: ");
                String cliente = scanner.nextLine();
                System.out.print("Objeto do Projeto: ");
                String projeto = scanner.nextLine();
                System.out.print("Prazo Total Estimado: ");
                String prazo = scanner.nextLine();
                System.out.print("Dias de Validade da Proposta: ");
                int validade = scanner.nextInt();
                scanner.nextLine();

                PropostaComercial prop = new PropostaComercial(cliente, projeto, prazo, validade, geradorEscolhido);

                System.out.print("Quantas fases tem esse projeto? ");
                int qtdFases = scanner.nextInt();
                scanner.nextLine();

                for (int i = 1; i <= qtdFases; i++) {
                    System.out.println("\nFase #" + i);
                    System.out.print("Nome da Fase: ");
                    String nomeFase = scanner.nextLine();
                    System.out.print("Entregável Principal: ");
                    String entregavel = scanner.nextLine();
                    System.out.print("Valor do Investimento desta Fase: ");
                    double inv = scanner.nextDouble();
                    scanner.nextLine();
                    prop.adicionarFase(nomeFase, entregavel, inv);
                }
                documento = prop;
            }
            case 4 -> {
                System.out.println("---[ Dados do Contrato Simplificado ]---");
                System.out.print("Nome do Contratante: ");
                String contratante = scanner.nextLine();
                System.out.print("Nome do Contratado: ");
                String contratado = scanner.nextLine();
                System.out.print("Objeto do Contrato: ");
                String objeto = scanner.nextLine();
                System.out.print("Valor Total do Acordo: ");
                double valor = scanner.nextDouble();
                scanner.nextLine();
                System.out.print("Condição de Pagamento: ");
                String condicao = scanner.nextLine();
                System.out.print("Cidade do Foro Jurídico: ");
                String foro = scanner.nextLine();

                ContratoSimplificado cont = new ContratoSimplificado(contratante, contratado, objeto, valor, condicao, foro, geradorEscolhido);

                System.out.print("Quantas cláusulas deseja adicionar? ");
                int qtdClausulas = scanner.nextInt();
                scanner.nextLine();

                for (int i = 1; i <= qtdClausulas; i++) {
                    System.out.print("Digite o texto para a Cláusula " + i + ": ");
                    String textoClausula = scanner.nextLine();
                    cont.adicionarClausula(textoClausula);
                }
                documento = cont;
            }
            default -> System.out.println(" Opção de documento inválida!");
        }

        if (documento != null) {
            System.out.println("\n>> Gerando o arquivo...");
            documento.geraArquivo();
        }

        System.out.println("\n====== OPERAÇÃO CONCLUÍDA SIMULTANEAMENTE ======");
        scanner.close();

    }
}