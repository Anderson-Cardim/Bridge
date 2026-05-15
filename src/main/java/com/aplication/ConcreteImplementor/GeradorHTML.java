package com.aplication.ConcreteImplementor;

import com.aplication.GeradorDeArquivo;

import java.io.FileWriter;
import java.io.IOException;

public class GeradorHTML implements GeradorDeArquivo {

    @Override
    public void gera(String conteudo) {
        String nomeArquivo = "documento_oficial.html";

        StringBuilder html = new StringBuilder();

        html.append("<!DOCTYPE html>\n")
                .append("<html lang=\"pt-BR\">\n")
                .append("<head>\n")
                .append("    <meta charset=\"UTF-8\">\n")
                .append("    <title>Documento Exportado</title>\n")
                .append("    <style>\n")
                .append("        body {\n")
                .append("            background-color: #1e1e1e;\n")
                .append("            color: #d4d4d4;\n")
                .append("            font-family: 'Courier New', Courier, monospace;\n")
                .append("            padding: 20px;\n")
                .append("        }\n")
                .append("        .container {\n")
                .append("            max-width: 650px;\n")
                .append("            margin: 0 auto;\n")
                .append("            background-color: #252526;\n")
                .append("            padding: 25px;\n")
                .append("            border-radius: 8px;\n")
                .append("            box-shadow: 0 4px 10px rgba(0,0,0,0.5);\n")
                .append("        }\n")
                .append("        pre {\n")
                .append("            margin: 0;\n")
                .append("            white-space: pre-wrap;\n")
                .append("            font-size: 14px;\n")
                .append("            line-height: 1.5;\n")
                .append("        }\n")
                .append("    </style>\n")
                .append("</head>\n")
                .append("<body>\n")
                .append("    <div class=\"container\">\n")
                .append("        <pre>");

        html.append(conteudo);

        html.append("</pre>\n")
                .append("    </div>\n")
                .append("</body>\n")
                .append("</html>");

        try (FileWriter writer = new FileWriter(nomeArquivo)) {
            writer.write(html.toString());
            System.out.println(" HTML Real gerado com sucesso: " + nomeArquivo);
        } catch (IOException e) {
            System.err.println(" Erro ao gerar o arquivo HTML: " + e.getMessage());
        }
    }
}
