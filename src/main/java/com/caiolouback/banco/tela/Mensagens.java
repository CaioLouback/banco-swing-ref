package com.caiolouback.banco.tela;

import java.awt.Component;
import javax.swing.JOptionPane;


public class Mensagens {
   
    public static void erro(Component pai, String texto){
        JOptionPane.showMessageDialog(pai, texto, "Erro", JOptionPane.ERROR_MESSAGE); 
    }
    
    public static void sucesso(Component pai, String texto){
        JOptionPane.showMessageDialog(pai, texto, "Sucesso", JOptionPane.INFORMATION_MESSAGE); 
    }
    
    
    
    
    
}
