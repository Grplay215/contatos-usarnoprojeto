package br.com.senai.gabriel.model;

import java.util.UUID;

public class Contato {

    public String nome;
    public String telefone;
    public String email;
    public String id = UUID.randomUUID().toString();

    public String dilatarContato(){
        String contatoDilatado = id + ";" + nome + ";" + email + ";" + telefone + "\n";
        return contatoDilatado;
    }
    public void obterDados(){




    }



}