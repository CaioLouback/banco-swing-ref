package com.caiolouback.banco.tela;

import com.caiolouback.banco.modelo.Cliente;


public class TelaCliente extends javax.swing.JFrame {

   private final Navegador navegador;
   
    public TelaCliente(Cliente cliente, Navegador navegador) {
        this.navegador = navegador;
        initComponents();
        Icones.aplicar(this);
        lblNome.setText("Seja Bem-vindo: " + cliente.getNome());
        pack();
        setLocationRelativeTo(null);
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        painel_cliente = new javax.swing.JPanel();
        btnSair = new javax.swing.JButton();
        lblNome = new javax.swing.JLabel();
        lblLogo = new javax.swing.JLabel();
        lblBoasVindas = new javax.swing.JLabel();
        btnEmprestimo = new javax.swing.JButton();
        btnExtrato = new javax.swing.JButton();
        btnTransferir = new javax.swing.JButton();
        lblSaldo = new javax.swing.JLabel();
        box = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Cliente");
        setResizable(false);

        btnSair.setText("Sair");
        btnSair.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSairActionPerformed(evt);
            }
        });

        lblNome.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblNome.setText("NOME DO CLIENTE");

        lblLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/logo3.png"))); // NOI18N

        lblBoasVindas.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblBoasVindas.setText("SEJA BEM-VINDO: ");

        btnEmprestimo.setText("Emprestimo");

        btnExtrato.setText("Extrato");

        btnTransferir.setText("Transferir");

        lblSaldo.setText("Saldo");

        box.setText("Mostrar Saldo");

        javax.swing.GroupLayout painel_clienteLayout = new javax.swing.GroupLayout(painel_cliente);
        painel_cliente.setLayout(painel_clienteLayout);
        painel_clienteLayout.setHorizontalGroup(
            painel_clienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(painel_clienteLayout.createSequentialGroup()
                .addGroup(painel_clienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(painel_clienteLayout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(lblLogo))
                    .addGroup(painel_clienteLayout.createSequentialGroup()
                        .addGap(231, 231, 231)
                        .addComponent(lblSaldo))
                    .addGroup(painel_clienteLayout.createSequentialGroup()
                        .addGap(206, 206, 206)
                        .addComponent(box))
                    .addGroup(painel_clienteLayout.createSequentialGroup()
                        .addGap(57, 57, 57)
                        .addComponent(btnTransferir)
                        .addGap(28, 28, 28)
                        .addComponent(btnExtrato)
                        .addGap(29, 29, 29)
                        .addComponent(btnEmprestimo)))
                .addContainerGap(39, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, painel_clienteLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(painel_clienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, painel_clienteLayout.createSequentialGroup()
                        .addComponent(lblBoasVindas)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblNome)
                        .addGap(133, 133, 133))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, painel_clienteLayout.createSequentialGroup()
                        .addComponent(btnSair)
                        .addGap(30, 30, 30))))
        );

        painel_clienteLayout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {btnEmprestimo, btnExtrato, btnSair, btnTransferir});

        painel_clienteLayout.setVerticalGroup(
            painel_clienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, painel_clienteLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(lblLogo)
                .addGap(18, 18, 18)
                .addGroup(painel_clienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblBoasVindas)
                    .addComponent(lblNome))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 77, Short.MAX_VALUE)
                .addGroup(painel_clienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTransferir)
                    .addComponent(btnExtrato)
                    .addComponent(btnEmprestimo))
                .addGap(58, 58, 58)
                .addComponent(lblSaldo)
                .addGap(18, 18, 18)
                .addComponent(box)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnSair)
                .addGap(11, 11, 11))
        );

        painel_clienteLayout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {btnEmprestimo, btnExtrato, btnSair, btnTransferir});

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(painel_cliente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(painel_cliente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSairActionPerformed
        navegador.sair(this);
    }//GEN-LAST:event_btnSairActionPerformed

   
   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JCheckBox box;
    private javax.swing.JButton btnEmprestimo;
    private javax.swing.JButton btnExtrato;
    private javax.swing.JButton btnSair;
    private javax.swing.JButton btnTransferir;
    private javax.swing.JLabel lblBoasVindas;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel lblSaldo;
    private javax.swing.JPanel painel_cliente;
    // End of variables declaration//GEN-END:variables
}
