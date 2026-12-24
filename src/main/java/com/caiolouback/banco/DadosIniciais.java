package com.caiolouback.banco;

import com.caiolouback.banco.modelo.Caixa;
import com.caiolouback.banco.modelo.Cliente;
import com.caiolouback.banco.modelo.Conta;
import com.caiolouback.banco.modelo.Cpf;
import com.caiolouback.banco.modelo.Gerente;
import com.caiolouback.banco.modelo.Senha;
import com.caiolouback.banco.repositorio.UsuarioRepositorio;


public class DadosIniciais {
    
    public static void carregar(UsuarioRepositorio repositorio){
        Gerente gerente = new Gerente("Eduarda", new Cpf("529.982.247-25"), Senha.criar("123".toCharArray()));
        Caixa caixa = new Caixa("Maria", new Cpf("111.444.777-35"), Senha.criar("321".toCharArray()));
        Cliente cliente = new Cliente("Caio", new Cpf("123.456.789-09"), Senha.criar("321".toCharArray()), new Conta("1"));
        repositorio.salvar(gerente,caixa,cliente);
    }
    
}
