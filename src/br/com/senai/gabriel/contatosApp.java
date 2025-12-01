package br.com.senai.gabriel;

import br.com.senai.gabriel.model.Contato;
import br.com.senai.gabriel.repository.RepositoryContato;

import java.util.Scanner;

public class contatosApp {
    public static void main(String[] args) {
        System.out.println("Contatos");

//        Scanner sc = new Scanner(System.in);
//
//        Contato c1 = new Contato();
//        System.out.println("Digite o nome do contato: ");
//        c1.nome = sc.nextLine();
//        System.out.println("Digite o email do contato: ");
//        c1.email =sc.nextLine();
//        System.out.println("Digite o telefone do contato: ");
//        c1.telefone = sc.nextLine();

        RepositoryContato rc = new RepositoryContato();
//        rc.contato = c1;
//        rc.gravar();
        rc.lista();


    }
}