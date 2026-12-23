package com.caiolouback.banco.modelo;


public abstract sealed class Usuario permits Cliente, Caixa, Gerente {
    private final String nome;
    private final Cpf cpf;
    private final Senha senha;
    
    protected Usuario(String nome, Cpf cpf, Senha senha){
        this.nome = nome;
        this.cpf = cpf;
        this. senha = senha;
    }
    
    public String getNome(){
        return nome;
    }
    
    public Cpf getCpf(){
        return cpf;
    }
    
    public boolean senhaConfere(char[] senha_){
        return senha.confere(senha_);
    }
    
}
