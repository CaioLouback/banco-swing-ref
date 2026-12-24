package com.caiolouback.banco.modelo.excecao;


public class ValorInvalidoException extends BancoException {
    public ValorInvalidoException(){
        super("Valor inválido!");
    }
}
