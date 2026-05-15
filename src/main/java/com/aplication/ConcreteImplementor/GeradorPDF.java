package com.aplication.ConcreteImplementor;

import com.aplication.GeradorDeArquivo;
import com.itextpdf.text.Document;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileOutputStream;

public class GeradorPDF implements GeradorDeArquivo {

    @Override
    public void gera(String conteudo) {
        Document documentoPdf = new Document();
        String nomeArquivo = "documento_oficial.pdf";

        try {
            PdfWriter.getInstance(documentoPdf, new FileOutputStream(nomeArquivo));

            documentoPdf.open();

            Font fonteCourier = new Font(Font.FontFamily.COURIER, 10, Font.NORMAL);

            String[] linhas = conteudo.split("\n");
            for (String linha : linhas) {
                if (linha.trim().isEmpty()) {
                    documentoPdf.add(new Paragraph(" ", fonteCourier));
                } else {
                    documentoPdf.add(new Paragraph(linha, fonteCourier));
                }
            }

            System.out.println("PDF Real gerado com sucesso: " + nomeArquivo);

        } catch (Exception e) {
            System.err.println("Erro ao gerar o arquivo PDF: " + e.getMessage());
        } finally {
            if (documentoPdf.isOpen()) {
                documentoPdf.close();
            }
        }
    }
}
