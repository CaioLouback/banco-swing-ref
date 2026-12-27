package com.caiolouback.banco;

import com.caiolouback.banco.repositorio.UsuarioRepositorio;
import com.caiolouback.banco.repositorio.UsuarioRepositorioMemoria;
import com.caiolouback.banco.servico.ServicoCadastro;
import com.caiolouback.banco.servico.ServicoConta;
import com.caiolouback.banco.servico.ServicoLogin;
import com.caiolouback.banco.tela.Navegador;



public class Main {

    public static void main(String[] args) {
        UsuarioRepositorio repositorio = new UsuarioRepositorioMemoria();
        DadosIniciais.carregar(repositorio);
        ServicoLogin login =  new ServicoLogin(repositorio);
        ServicoCadastro cadastro = new ServicoCadastro(repositorio);
        ServicoConta conta = new ServicoConta(repositorio);
        Navegador navegador = new Navegador(login, cadastro, conta);
        navegador.abrirLogin();
    }
}
