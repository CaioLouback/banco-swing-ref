package com.caiolouback.banco.tela;

import com.caiolouback.banco.modelo.Caixa;
import com.caiolouback.banco.modelo.Cliente;
import com.caiolouback.banco.modelo.Gerente;
import com.caiolouback.banco.modelo.Usuario;
import com.caiolouback.banco.servico.ServicoCadastro;
import com.caiolouback.banco.servico.ServicoLogin;
import javax.swing.JFrame;


public class Navegador {
    
    private final ServicoLogin servicoLogin;
    private final ServicoCadastro servicoCadastro;
    
    public Navegador(ServicoLogin servicoLogin, ServicoCadastro servicoCadastro) {
        this.servicoLogin = servicoLogin;
        this.servicoCadastro = servicoCadastro;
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
    
    
    
    
}
