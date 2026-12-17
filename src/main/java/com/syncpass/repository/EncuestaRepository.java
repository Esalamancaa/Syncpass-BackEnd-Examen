package com.syncpass.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.syncpass.model.Encuesta;

@Repository 
public interface EncuestaRepository extends JpaRepository<Encuesta, Integer>{

}
