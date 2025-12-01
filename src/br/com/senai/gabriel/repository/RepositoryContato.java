package br.com.senai.gabriel.repository;
import br.com.senai.gabriel.model.Contato;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class RepositoryContato {

    public Contato contato;
    private Path arquivo = Paths.get("/Users/25203680/Documents/ds1t/contatos.csv");

    public void gravar(){
        try {
            Files.writeString(arquivo, contato.dilatarContato(), StandardOpenOption.APPEND);
            System.out.println("contato " + contato.nome + " gravado com sucesso");
        } catch (IOException erro) {
            erro.printStackTrace();
            System.out.println("deu merda " + erro.getMessage());
        }
    }

    public void lista(){
        try {
            List<String> contatos = Files.readAllLines(arquivo);

            int contador = 0;
            while (contador < contatos.size()) {
                String[] linha = contatos.get(contador).split(";");
                System.out.println("nome: " + linha[1]);
                System.out.println("telefone: " + linha[3]);
                System.out.println("emain: " + linha[2]);
                System.out.println("--------------------------------------");
//                System.out.println(contatos.get(contador));
                contador++;
            }

        } catch (IOException error) {
            error.printStackTrace();
        }

    }

}
