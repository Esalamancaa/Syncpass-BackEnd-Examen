package com.syncpass.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.syncpass.model.Evento;

@Repository 
public interface EventoRepository extends JpaRepository<Evento, String>{
    List<Evento> findByActualizadoGreaterThan(Long since);

    @Modifying
    @Query("UPDATE Evento e SET e.cupos = e.cupos - 1, e.actualizado = :ahora "
            + "WHERE e.idEvento = :id AND e.cupos > 0")
    int descontarCupo(@Param("id") String id, @Param("ahora") Long ahora);
}
