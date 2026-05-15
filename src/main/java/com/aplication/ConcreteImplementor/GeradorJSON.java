package com.aplication.ConcreteImplementor;

import com.aplication.GeradorDeArquivo;

import java.io.FileWriter;
import java.io.IOException;

public class GeradorJSON implements GeradorDeArquivo {

    @Override
    public void gera(String conteudo) {
        String nomeArquivo = "nota_fiscal.json";

        try (FileWriter writer = new FileWriter(nomeArquivo)) {
            writer.write(conteudo);

            System.out.println(" Arquivo JSON real gerado com sucesso em: " + nomeArquivo);
        } catch (IOException e) {
            System.err.println(" Erro ao gravar o arquivo JSON: " + e.getMessage());
        }
    }
}
