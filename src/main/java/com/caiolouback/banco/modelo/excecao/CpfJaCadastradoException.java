package com.caiolouback.banco.modelo.excecao;

public class CpfJaCadastradoException extends BancoException {

    public CpfJaCadastradoException() {
        super("CPF já cadastrado!");
    }
}