package com.caiolouback.banco.modelo.excecao;


public class CredenciaisInvalidasException extends BancoException {
    public CredenciaisInvalidasException(){
        super("CPF ou senha incorretos!");
    }
    
}
