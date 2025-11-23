package com.ceiduns.entidades;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
public class Modalidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre de la modalidad es obligatorio")
    @Size(max = 50, message = "Máximo 50 caracteres")
    private String nombre;
}
