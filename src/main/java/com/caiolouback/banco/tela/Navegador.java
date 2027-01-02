package com.caiolouback.banco.tela;

import com.caiolouback.banco.modelo.Caixa;
import com.caiolouback.banco.modelo.Cliente;
import com.caiolouback.banco.modelo.Cpf;
import com.caiolouback.banco.modelo.Gerente;
import com.caiolouback.banco.modelo.Usuario;
import com.caiolouback.banco.servico.ServicoCadastro;
import com.caiolouback.banco.servico.ServicoConta;
import com.caiolouback.banco.servico.ServicoLogin;
import javax.swing.JFrame;


public class Navegador {
    
    private final ServicoLogin servicoLogin;
    private final ServicoCadastro servicoCadastro;
    private final ServicoConta servicoConta;
    
    public Navegador(ServicoLogin servicoLogin, ServicoCadastro servicoCadastro, ServicoConta servicoConta) {
        this.servicoLogin = servicoLogin;
        this.servicoCadastro = servicoCadastro;
        this.servicoConta = servicoConta;
    }
    
    public void abrirDeposito(JFrame pai) {
        new TelaDeposito(pai, servicoConta).setVisible(true);
    }

    public void abrirSaque(JFrame pai) {
        new TelaSaque(pai, servicoConta).setVisible(true);
    }
    
    public void abrirCadastro(JFrame pai) {
        new TelaCadastro(pai, servicoCadastro).setVisible(true);
    }
    
    public void abrirLogin(){
        TelaLogin lg = new TelaLogin(servicoLogin, this);
        lg.setVisible(true);
    }
    
    public void sair(JFrame atual){
        atual.dispose();
        abrirLogin();
    }
    
    public void abrirInicio(Usuario usuario){
        switch (usuario){
            case Cliente cliente: 
                new TelaCliente(cliente, this).setVisible(true);
                break;
            case Caixa caixa:
                new TelaCaixa(caixa, this).setVisible(true);
                break;
            case Gerente gerente:
                new TelaGerente(gerente, this).setVisible(true);
                break;

        }
    }
    
    public void abrirTransferencia(JFrame pai) {
        new TelaTransferencia(pai, servicoConta).setVisible(true);
    }

    public void abrirTransferenciaDoCliente(JFrame pai, Cpf cpfOrigem) {
        TelaTransferencia tela = new TelaTransferencia(pai, servicoConta);
        tela.travarOrigem(cpfOrigem);
        tela.setVisible(true);
    }
    
    public void abrirExtrato(JFrame pai, Cpf cpf) {
        new TelaExtrato(pai, servicoConta, cpf).setVisible(true);
    }
    
}
