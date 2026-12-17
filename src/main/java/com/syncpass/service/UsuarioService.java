package com.syncpass.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.syncpass.model.Usuario;
import com.syncpass.repository.UsuarioRepository;

@Service 
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository){
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Usuario> obtenerDesde(Long since) {

        return repository.findAll();
    }

    @Transactional
    public List<String> sincronizar(List<Usuario> lote) {
        List<String> aceptados = new ArrayList<>();
        for (Usuario u : lote) {
            repository.findById(u.getIdUsuario()).ifPresentOrElse(
                existente -> u.setPassword(existente.getPassword()),
                () -> {
                    if (u.getPassword() == null || u.getPassword().isBlank()) {
                        u.setPassword("");
                    }
                }
            );
            repository.save(u);
            aceptados.add(u.getIdUsuario());
        }
        return aceptados;
    }
}
