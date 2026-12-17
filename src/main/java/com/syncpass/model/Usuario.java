package com.syncpass.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity 
@Table(name = "usuarios")
@Data 
@NoArgsConstructor 
@AllArgsConstructor 
public class Usuario {
    @Id 
    @JsonProperty("id")
    @Column(name = "id_usuario", nullable = false)
    private String idUsuario;

    @JsonProperty("nombre")
    @Column(name = "nombre_usuario", nullable = false)
    private String nombreUsuario;

    @JsonProperty("correo")
    @Column(name = "correo_usuario", nullable = false)
    private String correoUsuario;

    @JsonProperty("tipoUsuario")
    @Column(name = "tipo_usuario", nullable = false)
    private String tipoUsuario;

    @JsonIgnore
    @Column(name = "password", nullable = false)
    private String password;
}