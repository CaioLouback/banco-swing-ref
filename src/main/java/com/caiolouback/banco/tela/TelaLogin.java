package com.caiolouback.banco.tela;

import com.caiolouback.banco.modelo.Cpf;
import com.caiolouback.banco.modelo.Usuario;
import com.caiolouback.banco.modelo.excecao.BancoException;
import com.caiolouback.banco.servico.ServicoLogin;


public class TelaLogin extends javax.swing.JFrame {

   
    private final char caractereOculto;
    private final ServicoLogin servicoLogin;
    private final Navegador navegador;
    
    
    
    public TelaLogin(ServicoLogin servicoLogin, Navegador navegador) {
        this.servicoLogin = servicoLogin;
        this.navegador = navegador;
        Icones.aplicar(this);
        initComponents();
        setLocationRelativeTo(null);
        caractereOculto = field_senha.getEchoChar();
        getRootPane().setDefaultButton(btn_entrar); // Enter entra
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        painel_principal = new javax.swing.JPanel();
        field_cpf = new javax.swing.JFormattedTextField();
        btn_entrar = new javax.swing.JButton();
        btn_criar_conta = new javax.swing.JButton();
        field_senha = new javax.swing.JPasswordField();
        lbl_cpf = new javax.swing.JLabel();
        lbl_senha = new javax.swing.JLabel();
        chkMostrarSenha = new javax.swing.JCheckBox();
        lbl_logo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Login");
        setResizable(false);

        painel_principal.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        try {
            field_cpf.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("###.###.###-##")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }

        btn_entrar.setText("Entrar");
        btn_entrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_entrarActionPerformed(evt);
            }
        });

        btn_criar_conta.setText("Criar");
        btn_criar_conta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_criar_contaActionPerformed(evt);
            }
        });

        lbl_cpf.setText("CPF:");

        lbl_senha.setText("Senha:");

        chkMostrarSenha.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        chkMostrarSenha.setText("Mostrar Senha");
        chkMostrarSenha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkMostrarSenhaActionPerformed(evt);
            }
        });

        lbl_logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/logo_login.png"))); // NOI18N

        javax.swing.GroupLayout painel_principalLayout = new javax.swing.GroupLayout(painel_principal);
        painel_principal.setLayout(painel_principalLayout);
        painel_principalLayout.setHorizontalGroup(
            painel_principalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, painel_principalLayout.createSequentialGroup()
                .addGroup(painel_principalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, painel_principalLayout.createSequentialGroup()
                        .addGroup(painel_principalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(painel_principalLayout.createSequentialGroup()
                                .addGap(74, 74, 74)
                                .addComponent(lbl_cpf)
                                .addGap(17, 17, 17))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, painel_principalLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(lbl_senha)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                        .addGroup(painel_principalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(field_senha)
                            .addComponent(field_cpf)
                            .addComponent(chkMostrarSenha, javax.swing.GroupLayout.Alignment.TRAILING)))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, painel_principalLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btn_entrar)
                        .addGap(18, 18, 18)
                        .addComponent(btn_criar_conta)))
                .addGap(90, 90, 90))
            .addGroup(painel_principalLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_logo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        painel_principalLayout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {btn_criar_conta, btn_entrar});

        painel_principalLayout.setVerticalGroup(
            painel_principalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(painel_principalLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_logo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addGroup(painel_principalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_cpf)
                    .addComponent(field_cpf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addGroup(painel_principalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(field_senha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_senha))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(chkMostrarSenha)
                .addGap(42, 42, 42)
                .addGroup(painel_principalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_entrar)
                    .addComponent(btn_criar_conta))
                .addGap(18, 18, 18))
        );

        painel_principalLayout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {btn_criar_conta, btn_entrar});

        painel_principalLayout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {field_cpf, field_senha});

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(painel_principal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(15, 15, 15))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(painel_principal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(16, 16, 16))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_entrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_entrarActionPerformed
        try{
            String candidato = field_cpf.getText();
            char[] senha = field_senha.getPassword();
            
            Cpf cpf = new Cpf(candidato);
            Usuario user = servicoLogin.autenticar(cpf, senha);
            navegador.abrirInicio(user);
            this.dispose();
        } catch(BancoException e) {
            Mensagens.erro(this, e.getMessage());
        }
        
    }//GEN-LAST:event_btn_entrarActionPerformed

    private void chkMostrarSenhaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkMostrarSenhaActionPerformed
        if(chkMostrarSenha.isSelected()){
           field_senha.setEchoChar((char) 0); 
        } else {
            field_senha.setEchoChar(caractereOculto);
        }
    }//GEN-LAST:event_chkMostrarSenhaActionPerformed

    private void btn_criar_contaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_criar_contaActionPerformed
        navegador.abrirCadastro(this);
    }//GEN-LAST:event_btn_criar_contaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_criar_conta;
    private javax.swing.JButton btn_entrar;
    private javax.swing.JCheckBox chkMostrarSenha;
    private javax.swing.JFormattedTextField field_cpf;
    private javax.swing.JPasswordField field_senha;
    private javax.swing.JLabel lbl_cpf;
    private javax.swing.JLabel lbl_logo;
    private javax.swing.JLabel lbl_senha;
    private javax.swing.JPanel painel_principal;
    // End of variables declaration//GEN-END:variables
}
