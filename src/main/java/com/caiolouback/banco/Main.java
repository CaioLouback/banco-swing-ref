package com.caiolouback.banco;

import com.caiolouback.banco.repositorio.UsuarioRepositorio;
import com.caiolouback.banco.repositorio.UsuarioRepositorioMemoria;
import com.caiolouback.banco.servico.ServicoLogin;
import com.caiolouback.banco.tela.Navegador;



public class Main {

    public static void main(String[] args) {
        UsuarioRepositorio repositorio = new UsuarioRepositorioMemoria();
        DadosIniciais.carregar(repositorio);
        ServicoLogin login =  new ServicoLogin(repositorio);
        Navegador navegador = new Navegador(login);
        navegador.abrirLogin();
    }
}
