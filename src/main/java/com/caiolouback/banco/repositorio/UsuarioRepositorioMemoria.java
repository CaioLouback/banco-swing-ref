
package com.caiolouback.banco.repositorio;

import com.caiolouback.banco.modelo.Cpf;
import com.caiolouback.banco.modelo.Usuario;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;


public class UsuarioRepositorioMemoria implements UsuarioRepositorio {
    
    private final Map<Cpf, Usuario> usuariosPorCpf = new HashMap<>();
    
    @Override
    public void salvar(Usuario... usuarios){
        for(Usuario user : usuarios){
            usuariosPorCpf.put(user.getCpf(), user);
        }
    }
    
    @Override
    public Optional<Usuario> buscarCpf(Cpf cpf){
        return Optional.ofNullable(usuariosPorCpf.get(cpf));
    }
    
    @Override
    public List<Usuario> listar(){
        return List.copyOf(usuariosPorCpf.values());
    }
    
    
}
