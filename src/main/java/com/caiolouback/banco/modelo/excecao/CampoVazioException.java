package com.caiolouback.banco.modelo.excecao;

public class CampoVazioException extends BancoException {

    public CampoVazioException() {
        super("Preencha todos os campos!");
    }
}
