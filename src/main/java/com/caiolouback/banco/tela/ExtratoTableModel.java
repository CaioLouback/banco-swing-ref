package com.caiolouback.banco.tela;

import com.caiolouback.banco.modelo.Transacao;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ExtratoTableModel extends AbstractTableModel {

    private final List<Transacao> transacoes;

    public ExtratoTableModel(List<Transacao> transacoes) {
        this.transacoes = transacoes;
    }

    @Override
    public int getRowCount() {
        return transacoes.size();
    }

    @Override
    public int getColumnCount() {
        return 2;
    }

    @Override
    public String getColumnName(int coluna) {
        if (coluna == 0) {
            return "Operação";
        }
        return "Valor";
    }

    @Override
    public Object getValueAt(int linha, int coluna) {
        int ultima = transacoes.size() - 1;
        Transacao transacao = transacoes.get(ultima - linha);

        if (coluna == 0) {
            return transacao.tipo().getDescricao();
        }

        String valor = Formatos.dinheiro(transacao.valor());

        if (transacao.tipo().isEntrada()) {
            return "+ " + valor;
        }
        return "- " + valor;
    }
}
