package com.ceiduns.entidades;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
public class Aula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "El número de aula es obligatorio")
    @Min(value = 1, message = "El número mínimo de aula es 1")
    private Integer numero;

    @NotNull(message = "La capacidad es obligatoria")
    @Min(value = 5, message = "Capacidad mínima: 5 alumnos")
    @Max(value = 100, message = "Capacidad máxima: 100 alumnos")
    private Integer capacidad;

    @NotBlank(message = "La ubicación es obligatoria")
    @Size(max = 100, message = "Máximo 100 caracteres")
    private String ubicacion;
}
