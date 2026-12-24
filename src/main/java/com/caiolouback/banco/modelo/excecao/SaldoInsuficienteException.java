package com.caiolouback.banco.modelo.excecao;


public class SaldoInsuficienteException extends BancoException {
    public SaldoInsuficienteException(){
        super("Saldo insuficiente!");
    }
}
