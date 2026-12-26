package com.caiolouback.banco.servico;

import com.caiolouback.banco.modelo.Cliente;
import com.caiolouback.banco.modelo.Cpf;
import com.caiolouback.banco.modelo.Usuario;
import com.caiolouback.banco.modelo.excecao.ClienteNaoEncontradoException;
import com.caiolouback.banco.modelo.excecao.CredenciaisInvalidasException;
import com.caiolouback.banco.repositorio.UsuarioRepositorio;
import java.math.BigDecimal;
import java.util.Optional;

public class ServicoConta {

    private final UsuarioRepositorio repositorio;

    public ServicoConta(UsuarioRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public BigDecimal consultarSaldo(Cpf cpf) {
        Cliente cliente = buscarCliente(cpf);
        return cliente.getConta().getSaldo();
    }

    public void depositar(Cpf cpf, BigDecimal valor) {
        Cliente cliente = buscarCliente(cpf);
        cliente.getConta().depositar(valor);
        repositorio.salvar(cliente);
    }

    public void sacar(Cpf cpf, char[] senha, BigDecimal valor) {
        Cliente cliente = buscarCliente(cpf);

        if (!cliente.senhaConfere(senha)) {
            throw new CredenciaisInvalidasException();
        }

        cliente.getConta().sacar(valor);
        repositorio.salvar(cliente);
    }

    private Cliente buscarCliente(Cpf cpf) {
        Optional<Usuario> encontrado = repositorio.buscarCpf(cpf);

        if (encontrado.isPresent() && encontrado.get() instanceof Cliente) {
            return (Cliente) encontrado.get();
        }

        throw new ClienteNaoEncontradoException();
    }
}
