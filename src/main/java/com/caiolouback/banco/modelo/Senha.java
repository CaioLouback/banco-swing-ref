package com.caiolouback.banco.modelo;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;


public class Senha {
    private final byte[] hash;
    
    private Senha(byte[] hash){
        this.hash = hash;
    }
    
    public static Senha criar(char[] senha){
        return new Senha(calcularHash(senha));
    }
    
    public boolean confere(char[] senha){
        return MessageDigest.isEqual(hash, calcularHash(senha));
    }
    
    private static byte[] calcularHash(char[] senha){
        try {
            byte[] bytesDaSenha = new String(senha).getBytes(StandardCharsets.UTF_8);
            return MessageDigest.getInstance("SHA-256").digest(bytesDaSenha);
        } catch(NoSuchAlgorithmException e) {
            throw new IllegalStateException("Erro ao calcular o hash da senha!", e);
        }
    }
    
    
}
