
package com.caiolouback.banco.modelo;

public enum TipoTransacao {
    DEPOSITO("Depósito", true),
    SAQUE("Saque", false),
    TRANSFERENCIA_ENVIADA("Transferência enviada", false),
    TRANSFERENCIA_RECEBIDA("Transferência recebida", true),
    EMPRESTIMO("Empréstimo", true);

    private final String descricao;
    private final boolean entrada;

    private TipoTransacao(String descricao, boolean entrada) {
        this.descricao = descricao;
        this.entrada = entrada;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean isEntrada() {
        return entrada;
    }
}
