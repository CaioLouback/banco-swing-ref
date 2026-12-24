package com.caiolouback.banco.modelo;

import com.caiolouback.banco.modelo.excecao.OperacaoInvalidaException;
import com.caiolouback.banco.modelo.excecao.SaldoInsuficienteException;
import com.caiolouback.banco.modelo.excecao.ValorInvalidoException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


public class Conta {
    private final String numero;
    private BigDecimal saldo = BigDecimal.ZERO;
    private final List<Transacao> transacoes = new ArrayList<>();
   
    
    protected Conta(String numero){
        this.numero = numero;
        creditar(new BigDecimal("100.00"), TipoTransacao.DEPOSITO);
        
    }
    
    public BigDecimal saldoDisponivel(){
        return saldo.add(saldo);
    }
    
    private void validarValor(BigDecimal valor){
        if(valor.signum() <= 0 || valor.scale() > 2){
            throw new ValorInvalidoException();
        }
    }
    
    private void creditar(BigDecimal valor, TipoTransacao tipo){
        saldo = saldo.add(valor);
        transacoes.add(new Transacao(tipo, valor));
    }
    
    private void debitar(BigDecimal valor, TipoTransacao tipo){
        if(valor.compareTo(saldoDisponivel()) >0){
            throw new SaldoInsuficienteException();
        }
        saldo = saldo.subtract(valor);
        transacoes.add(new Transacao(tipo, valor));
    }
    
    public void depositar(BigDecimal valor){
        validarValor(valor);
        creditar(valor, TipoTransacao.DEPOSITO);
    }
    
    public void sacar(BigDecimal valor){
        validarValor(valor);
        debitar(valor, TipoTransacao.SAQUE);
    }
    
    public void transferirPara(Conta destino, BigDecimal valor){
        if(destino == this){
            throw new OperacaoInvalidaException();
        }
        validarValor(valor);
        debitar(valor, TipoTransacao.TRANSFERENCIA_ENVIADA);
        destino.creditar(valor, TipoTransacao.TRANSFERENCIA_RECEBIDA);
    }
    
    public String getNumero(){
        return numero;
    }
    
    public BigDecimal getSaldo(){
        return saldo;
    }
    
    public List<Transacao> getTransacoes(){
        return List.copyOf(transacoes);
    }
    
    
    
}
