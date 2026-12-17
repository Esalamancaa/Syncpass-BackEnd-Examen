package com.syncpass.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity 
@Table(name = "Encuestas")
@Data 
@NoArgsConstructor 
@AllArgsConstructor 
public class Encuesta {
    @Id 
    @Column(name = "id_encuesta", nullable = false)
        private String idEncuesta;

    @Column(name = "id_evento", nullable = false)
        private String eventoId;
    
    @Column(name = "id_usuario", nullable = false)
        private String usuarioId;

    @Column(name = "satisfaccion", nullable = false)
        private String satisfaccion;

    @Column(name = "recomendacion", nullable = false)
        private String recomendacion;
    
    @Column(name = "utilidad", nullable = false)
        private String utilidad;
    
    @Column(name = "comentario", nullable = false)
        private String comentario;
}
