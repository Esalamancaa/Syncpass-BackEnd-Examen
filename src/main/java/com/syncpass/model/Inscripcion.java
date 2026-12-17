package com.syncpass.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "inscripciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Inscripcion {
    @Id
    @Column(name = "id_inscripcion", nullable = false, length = 80)
    private String id;

    @Column(name = "id_usuario", nullable = false)
    private String usuarioId;

    @Column(name = "id_evento", nullable = false)
    private String eventoId;

    @Column(name = "asistio", nullable = false)
    private Boolean asistio;

    @Column(name = "fecha_inscripcion", nullable = false)
    private Long fechaInscripcion;

    @Column(name = "actualizado", nullable = false)
    private Long actualizado;
}
