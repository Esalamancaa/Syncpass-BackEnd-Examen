package com.syncpass.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.syncpass.model.Proyecto;

@Repository 
public interface ProyectoRepository extends JpaRepository<Proyecto, Integer>{
    
    List<Proyecto> findByActualizadoGreaterThan(Long since);

}
