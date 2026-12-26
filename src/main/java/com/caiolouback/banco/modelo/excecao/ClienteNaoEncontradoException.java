package com.caiolouback.banco.modelo.excecao;

public class ClienteNaoEncontradoException extends BancoException {

    public ClienteNaoEncontradoException() {
        super("Cliente não encontrado!");
    }
}