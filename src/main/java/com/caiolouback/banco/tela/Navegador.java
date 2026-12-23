package com.caiolouback.banco.tela;

import com.caiolouback.banco.modelo.Caixa;
import com.caiolouback.banco.modelo.Cliente;
import com.caiolouback.banco.modelo.Gerente;
import com.caiolouback.banco.modelo.Usuario;
import javax.swing.JFrame;


public class Navegador {
    
    public static void abrirLogin(){
        TelaLogin lg = new TelaLogin();
        lg.setVisible(true);
    }
    
    public static void sair(JFrame atual){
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
