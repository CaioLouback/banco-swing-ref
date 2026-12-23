package com.caiolouback.banco.repositorio;

import com.caiolouback.banco.modelo.Cpf;
import com.caiolouback.banco.modelo.Usuario;
import java.util.List;
import java.util.Optional;


public interface UsuarioRepositorio {

    void salvar(Usuario... usuarios);
    Optional<Usuario> buscarCpf(Cpf cpf);
    List<Usuario> listar();
    
}
