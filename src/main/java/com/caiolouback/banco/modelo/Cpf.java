package com.caiolouback.banco.modelo;

import com.caiolouback.banco.modelo.excecao.CpfInvalidoException;

public record Cpf(String numero) {
    
    public Cpf{
        if(numero == null){
            throw new CpfInvalidoException();
        }
        
        numero = numero.replaceAll("\\D", "");
        
        if(numero.length() != 11 || todosIguais(numero)){
            throw new CpfInvalidoException();
        }
        
        int primeiroDigito = numero.charAt(9) - '0';
        int segundoDigito = numero.charAt(10) - '0';
        
        if(calculaDigito(numero, 9) != primeiroDigito || calculaDigito(numero, 10) != segundoDigito){
            throw new CpfInvalidoException();
        }     
    }

    public String formatado(){
        return numero.substring(0,3) + "." + numero.substring(3,6) + "." +
                numero.substring(6,9) + "-" + numero.substring(9); 
    }
    
    private static boolean todosIguais(String numero){
        for(int i = 1; i < numero.length(); i++){
            if(numero.charAt(i) != numero.charAt(i)){
                return false;
            }
        }
        return true;
    }
    
    private static int calculaDigito(String numero, int quantidade){
        int soma = 0;
        int peso = quantidade +1;
        
        for(int i = 1; i < quantidade; i++){
            int digito = numero.charAt(i) - '0';
            soma += digito * peso;
            peso--;
        }
        
        int resto = soma *10 %11;
        
        if(resto == 10){
            return 0;
        } else {
            return resto;
        }
        
    }
    
    
    
    
}
