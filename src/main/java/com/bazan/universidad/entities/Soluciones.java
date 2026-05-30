package com.bazan.universidad.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

/**
 * Entidad que representa una Solución propuesta dentro del sistema.
 * <p>
 * Las soluciones son alternativas identificadas durante el análisis de
 * problemas. Pueden estar asociadas a múltiples {@link ProyectoDeGrado}
 * y a múltiples {@link Estudiante}.
 * </p>
 *
 * @author Bazan Sofia
 * @version 1.0
 * @see ProyectoDeGrado
 * @see Estudiante
 */
@Entity
@Table(name = "soluciones")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Soluciones extends Base {

    /**
     * Descripción de las alternativas de solución propuestas.
     * Campo obligatorio, no puede estar vacío.
     */
    @NotBlank(message = "Las alternativas de solución son obligatorias")
    @Column(name = "alternativas", columnDefinition = "text", nullable = false)
    private String alternativas;

    /**
     * Proyectos de grado que utilizan esta solución.
     * Se ignora en la serialización JSON para evitar referencias circulares.
     */
    @JsonIgnore
    @OneToMany(mappedBy = "solucion")
    private List<ProyectoDeGrado> proyectos;

    /**
     * Estudiantes que proponen o trabajan con esta solución.
     * Se ignora en la serialización JSON para evitar referencias circulares.
     */
    @JsonIgnore
    @ManyToMany(mappedBy = "soluciones")
    private List<Estudiante> estudiantes;
}
