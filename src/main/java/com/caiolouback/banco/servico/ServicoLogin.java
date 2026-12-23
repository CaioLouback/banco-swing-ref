package com.caiolouback.banco.servico;

import com.caiolouback.banco.modelo.Cpf;
import com.caiolouback.banco.modelo.Usuario;
import com.caiolouback.banco.modelo.excecao.CredenciaisInvalidasException;
import com.caiolouback.banco.repositorio.UsuarioRepositorio;
import java.util.Optional;


public class ServicoLogin {
   private final UsuarioRepositorio repositorio;
   
   public ServicoLogin(UsuarioRepositorio repositorio){
       this.repositorio = repositorio;
   }
   
public Usuario autenticar(Cpf cpf, char[] senha){
    Optional<Usuario> encontrado = repositorio.buscarCpf(cpf);
    
    if(encontrado.isEmpty()){
        throw new CredenciaisInvalidasException();
    }
    
    Usuario usuario = encontrado.get();
    
    if(!usuario.senhaConfere(senha)){
        throw new CredenciaisInvalidasException();
    }
    return usuario;
   }
   
}
