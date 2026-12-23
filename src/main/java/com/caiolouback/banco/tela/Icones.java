package com.caiolouback.banco.tela;

import javax.swing.ImageIcon;
import javax.swing.JFrame;


public class Icones {
    public static void aplicar(JFrame janela){
        janela.setIconImage(new ImageIcon(Icones.class.getResource("/imagens/icone.png")).getImage());
    }
    
}
