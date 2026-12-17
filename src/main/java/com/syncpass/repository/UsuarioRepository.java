package com.syncpass.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.syncpass.model.Usuario;

@Repository 
public interface UsuarioRepository extends JpaRepository<Usuario, String>{

}
