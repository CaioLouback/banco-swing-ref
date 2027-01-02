package com.caiolouback.banco.modelo.excecao;

public class PersistenciaException extends BancoException {

    public PersistenciaException() {
        super("Erro ao acessar os dados do banco!");
    }
}
