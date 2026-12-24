package com.caiolouback.banco.modelo;


public final class Cliente extends Usuario{
    
     private final Conta conta;

    public Cliente(String nome, Cpf cpf, Senha senha, Conta conta) {
        super(nome, cpf, senha);
        this.conta = conta;
    }

    public Conta getConta() {
        return conta;
    }
}
