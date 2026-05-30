package com.bazan.universidad.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

/**
 * Entidad que representa un Proyecto de Grado dentro del sistema universitario.
 * <p>
 * Un proyecto de grado tiene un título, alcance, costo, objetivos y plan.
 * Está asociado a una {@link Soluciones solución}, puede tener múltiples
 * {@link EjecucionDelProyecto ejecuciones} y múltiples {@link Estudiante estudiantes}.
 * </p>
 *
 * @author Bazan Sofia
 * @version 1.0
 * @see Soluciones
 * @see EjecucionDelProyecto
 * @see Estudiante
 */
@Entity
@Table(name = "proyectodegrado")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProyectoDeGrado extends Base {

    /**
     * Título descriptivo del proyecto de grado.
     * Campo obligatorio, no puede estar vacío.
     */
    @NotBlank(message = "El título del proyecto es obligatorio")
    @Column(name = "titulo", nullable = false)
    private String titulo;

    /**
     * Descripción del alcance del proyecto.
     */
    @Column(name = "alcance")
    private String alcance;

    /**
     * Costo estimado del proyecto en pesos.
     * Debe ser un valor positivo.
     */
    @Min(value = 0, message = "El costo no puede ser negativo")
    @Column(name = "costo")
    private Integer costo;

    /**
     * Descripción detallada del objetivo principal del proyecto.
     */
    @Column(name = "objetivo", columnDefinition = "text")
    private String objetivo;

    /**
     * Plan de trabajo detallado del proyecto.
     */
    @Column(name = "plan_del_proyecto", columnDefinition = "text")
    private String planDelProyecto;

    /**
     * Tiempo estimado de realización del proyecto, en meses.
     * Debe ser un valor positivo.
     */
    @Min(value = 1, message = "El tiempo de realización debe ser al menos 1 mes")
    @Column(name = "tiempo_de_realizacion")
    private Integer tiempoDeRealizacion;

    /**
     * Índice de viabilidad del proyecto, de 0 a 10.
     */
    @Min(value = 0, message = "La viabilidad no puede ser negativa")
    @Column(name = "viabilidad")
    private Integer viabilidad;

    /**
     * Solución en la que se basa el proyecto de grado.
     */
    @ManyToOne
    @JoinColumn(name = "id_solucion")
    private Soluciones solucion;

    /**
     * Lista de ejecuciones asociadas a este proyecto.
     * Se ignora en la serialización JSON para evitar referencias circulares.
     */
    @JsonIgnore
    @OneToMany(mappedBy = "proyecto", cascade = CascadeType.ALL)
    private List<EjecucionDelProyecto> ejecuciones;

    /**
     * Lista de estudiantes que trabajan en este proyecto.
     * Se ignora en la serialización JSON para evitar referencias circulares.
     */
    @JsonIgnore
    @OneToMany(mappedBy = "proyectoDeGrado")
    private List<Estudiante> estudiantes;
}
