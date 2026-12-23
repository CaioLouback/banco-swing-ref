package com.caiolouback.banco;

import com.caiolouback.banco.modelo.Cliente;
import com.caiolouback.banco.modelo.Cpf;
import com.caiolouback.banco.modelo.Senha;
import com.caiolouback.banco.tela.TelaCliente;

public class Main {

    public static void main(String[] args) {
        //TelaLogin lg = new TelaLogin();
        //lg.setVisible(true);
        Cliente ana = new Cliente("Duda", new Cpf("529.982.247-25"), Senha.criar("kaka123".toCharArray()));
        new TelaCliente(ana).setVisible(true);
    }
}
