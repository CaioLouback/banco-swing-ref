package com.caiolouback.banco.repositorio;

import com.caiolouback.banco.modelo.Caixa;
import com.caiolouback.banco.modelo.Cliente;
import com.caiolouback.banco.modelo.Cpf;
import com.caiolouback.banco.modelo.Gerente;
import com.caiolouback.banco.modelo.Usuario;
import com.caiolouback.banco.modelo.excecao.PersistenciaException;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class UsuarioRepositorioJson implements UsuarioRepositorio {

    private final Path arquivo;
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private final Map<Cpf, Usuario> usuariosPorCpf = new LinkedHashMap<>();

    public UsuarioRepositorioJson(Path arquivo) {
        this.arquivo = arquivo;
        carregar();
    }

    @Override
    public void salvar(Usuario... usuarios) {
        for (Usuario usuario : usuarios) {
            usuariosPorCpf.put(usuario.getCpf(), usuario);
        }
        gravar();
    }

    @Override
    public Optional<Usuario> buscarCpf(Cpf cpf) {
        return Optional.ofNullable(usuariosPorCpf.get(cpf));
    }

    @Override
    public List<Usuario> listar() {
        return List.copyOf(usuariosPorCpf.values());
    }

    private void carregar() {
        if (!Files.exists(arquivo)) {
            return;
        }

        try {
            String json = Files.readString(arquivo);
            DadosDoBanco dados = gson.fromJson(json, DadosDoBanco.class);

            if (dados == null) {
                return;
            }

            guardarNoMapa(dados.clientes);
            guardarNoMapa(dados.caixas);
            guardarNoMapa(dados.gerentes);
        } catch (IOException | JsonParseException e) {
            throw new PersistenciaException();
        }
    }

    private void guardarNoMapa(List<? extends Usuario> usuarios) {
        for (Usuario usuario : usuarios) {
            usuariosPorCpf.put(usuario.getCpf(), usuario);
        }
    }

    private void gravar() {
        DadosDoBanco dados = new DadosDoBanco();

        for (Usuario usuario : usuariosPorCpf.values()) {
            switch (usuario) {
                case Cliente cliente:
                    dados.clientes.add(cliente);
                    break;
                case Caixa caixa:
                    dados.caixas.add(caixa);
                    break;
                case Gerente gerente:
                    dados.gerentes.add(gerente);
                    break;
            }
        }

        try {
            Path pasta = arquivo.getParent();
            Path temporario = pasta.resolve("usuarios.tmp");

            Files.createDirectories(pasta);
            Files.writeString(temporario, gson.toJson(dados));
            Files.move(temporario, arquivo, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new PersistenciaException();
        }
    }
}
