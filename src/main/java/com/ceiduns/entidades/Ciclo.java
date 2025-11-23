package com.ceiduns.entidades;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
public class Ciclo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "idioma_id", nullable = false)
    private Idioma idioma;

    @ManyToOne
    @JoinColumn(name = "nivel_id", nullable = false)
    private Nivel nivel;

    @ManyToOne
    @JoinColumn(name = "modalidad_id", nullable = false)
    private Modalidad modalidad;

    @ManyToOne
    @JoinColumn(name = "horario_id", nullable = false)
    private Horario horario;

    @ManyToOne
    @JoinColumn(name = "profesor_id", nullable = false)
    private Profesor profesor;

    @NotNull(message = "El grupo es obligatorio")
    @Min(value = 1, message = "El grupo debe ser al menos 1")
    private Integer grupo;

    @NotBlank(message = "El estado es obligatorio")
    @Size(max = 50, message = "Máximo 20 caracteres")
    private String estado;
    
    @NotNull(message = "La número de ciclo es obligatorio")
    @Min(value = 1, message = "Ciclo mínimo: 1")
    @Max(value = 12, message = "Ciclo máximo: 12")
    private Integer numero;
}
