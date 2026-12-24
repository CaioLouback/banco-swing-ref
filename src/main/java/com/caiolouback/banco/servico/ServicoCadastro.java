package com.caiolouback.banco.servico;

import com.caiolouback.banco.modelo.Cliente;
import com.caiolouback.banco.modelo.Conta;
import com.caiolouback.banco.modelo.Cpf;
import com.caiolouback.banco.modelo.Senha;
import com.caiolouback.banco.modelo.Usuario;
import com.caiolouback.banco.modelo.excecao.CampoVazioException;
import com.caiolouback.banco.modelo.excecao.CpfJaCadastradoException;
import com.caiolouback.banco.repositorio.UsuarioRepositorio;

public class ServicoCadastro {

    private final UsuarioRepositorio repositorio;

    public ServicoCadastro(UsuarioRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public void cadastrarCliente(String nome, Cpf cpf, char[] senha) {
        if (nome.isBlank() || senha.length == 0) {
            throw new CampoVazioException();
        }

        if (repositorio.buscarCpf(cpf).isPresent()) {
            throw new CpfJaCadastradoException();
        }

        Conta conta = new Conta(gerarNumeroDaConta());
        Cliente cliente = new Cliente(nome.trim(), cpf, Senha.criar(senha), conta);
        repositorio.salvar(cliente);
    }

    private String gerarNumeroDaConta() {
        int quantidade = 0;

        for (Usuario usuario : repositorio.listar()) {
            if (usuario instanceof Cliente) {
                quantidade++;
            }
        }

        return String.valueOf(quantidade + 1);
    }
}
