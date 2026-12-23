package com.caiolouback.banco;

import com.caiolouback.banco.repositorio.UsuarioRepositorio;
import com.caiolouback.banco.repositorio.UsuarioRepositorioMemoria;
import com.caiolouback.banco.servico.ServicoLogin;
import com.caiolouback.banco.tela.Navegador;



public class Main {

    public static void main(String[] args) {
        UsuarioRepositorio user = new UsuarioRepositorioMemoria();
        DadosIniciais.carregar(user);
        ServicoLogin login =  new ServicoLogin(user);
        Navegador navegador = new Navegador();
        navegador.abrirLogin();
    }
}
