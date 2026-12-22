package com.caiolouback.banco.modelo.excecao;


public class CpfInvalidoException extends BancoException{
    public CpfInvalidoException (){
        super("CPF Inválido!");
    }
    
}
