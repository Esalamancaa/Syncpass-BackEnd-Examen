package com.syncpass.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.syncpass.model.Evento;

@Repository 
public interface EventoRepository extends JpaRepository<Evento, String>{
    List<Evento> findByActualizadoGreaterThan(Long since);
}
