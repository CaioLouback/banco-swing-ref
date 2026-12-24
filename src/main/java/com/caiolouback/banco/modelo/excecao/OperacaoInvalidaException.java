package com.caiolouback.banco.modelo.excecao;


public class OperacaoInvalidaException extends BancoException {
    public OperacaoInvalidaException(){
        super("Operação inválida!");
    }
}
