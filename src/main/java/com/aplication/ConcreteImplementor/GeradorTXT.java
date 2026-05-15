package com.aplication.ConcreteImplementor;

import com.aplication.GeradorDeArquivo;

import java.io.FileWriter;
import java.io.IOException;

public class GeradorTXT implements GeradorDeArquivo {

    public void gera ( String conteudo ) {
        String nomeArquivo = "documento.txt";

        try (FileWriter writer = new FileWriter(nomeArquivo)) {

            writer.write(conteudo);

            System.out.println(" Arquivo TXT Real gerado com sucesso: " + nomeArquivo);

        } catch (IOException e) {
            System.err.println(" Erro ao gravar o arquivo TXT: " + e.getMessage());
        }
    }
}
