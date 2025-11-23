package com.ceiduns.entidades;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
public class Horario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Los días son obligatorios")
    @Size(max = 50, message = "Máximo 50 caracteres")
    private String dias;

    @NotBlank(message = "El turno es obligatorio")
    @Size(max = 50, message = "Máximo 50 caracteres")
    private String turno;

    @ManyToOne
    @JoinColumn(name = "aula_id", nullable = false)
    private Aula aula;
}
