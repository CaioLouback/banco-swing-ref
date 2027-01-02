package com.caiolouback.banco;

import com.caiolouback.banco.repositorio.UsuarioRepositorio;
import com.caiolouback.banco.repositorio.UsuarioRepositorioJson;
import com.caiolouback.banco.servico.ServicoCadastro;
import com.caiolouback.banco.servico.ServicoConta;
import com.caiolouback.banco.servico.ServicoLogin;
import com.caiolouback.banco.tela.Navegador;
import java.nio.file.Path;

public class Main {

    public static void main(String[] args) {
        Path arquivo = Path.of(System.getProperty("user.home"), ".banco-swing", "usuarios.json");
        UsuarioRepositorio repositorio = new UsuarioRepositorioJson(arquivo);

        if (repositorio.listar().isEmpty()) {
            DadosIniciais.carregar(repositorio);
        }

        ServicoLogin login = new ServicoLogin(repositorio);
        ServicoCadastro cadastro = new ServicoCadastro(repositorio);
        ServicoConta conta = new ServicoConta(repositorio);
        Navegador navegador = new Navegador(login, cadastro, conta);
        navegador.abrirLogin();
    }
}