package com.bazan.universidad.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

/**
 * Entidad que representa a un Estudiante universitario dentro del sistema.
 * <p>
 * El estudiante está inscripto en una {@link Universidad}, puede participar
 * en un {@link ProyectoDeGrado}, ser guiado por varios {@link PersonalDocente}
 * y proponer múltiples {@link Soluciones}.
 * </p>
 *
 * @author Bazan Sofia
 * @version 1.0
 * @see Universidad
 * @see ProyectoDeGrado
 * @see PersonalDocente
 * @see Soluciones
 */
@Entity
@Table(name = "estudiante")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Estudiante extends Base {

    /**
     * Documento Nacional de Identidad del estudiante.
     * Solo puede contener dígitos numéricos.
     */
    @Pattern(regexp = "\\d+", message = "El DNI solo puede contener números")
    @Column(name = "dni")
    private String dni;

    /**
     * Nombre del estudiante. Campo obligatorio.
     */
    @NotBlank(message = "El nombre del estudiante es obligatorio")
    @Column(name = "nombre")
    private String nombre;

    /**
     * Apellido del estudiante. Campo obligatorio.
     */
    @NotBlank(message = "El apellido del estudiante es obligatorio")
    @Column(name = "apellido")
    private String apellido;

    /**
     * Indica el grado académico al que aspira el estudiante (ej: 1 = Licenciatura, 2 = Maestría).
     */
    @Column(name = "aspirante_a_grado")
    private Integer aspiranteAGrado;

    /**
     * Universidad a la que pertenece el estudiante.
     * Campo obligatorio.
     */
    @NotNull(message = "La universidad es obligatoria")
    @ManyToOne
    @JoinColumn(name = "id_universidad", nullable = false)
    private Universidad universidad;

    /**
     * Proyecto de grado en el que participa el estudiante.
     */
    @ManyToOne
    @JoinColumn(name = "id_proyecto_grado")
    private ProyectoDeGrado proyectoDeGrado;

    /**
     * Ejecución del proyecto en la que participa el estudiante.
     */
    @ManyToOne
    @JoinColumn(name = "id_ejecucion_proyecto")
    private EjecucionDelProyecto ejecucionDelProyecto;

    /**
     * Lista de docentes que guían al estudiante.
     */
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "estudiante_personaldocente",
        joinColumns = @JoinColumn(name = "id_estudiante"),
        inverseJoinColumns = @JoinColumn(name = "id_docente")
    )
    private List<PersonalDocente> personalDocentes;

    /**
     * Lista de soluciones propuestas por el estudiante.
     */
    @ManyToMany
    @JoinTable(
        name = "estudiante_soluciones",
        joinColumns = @JoinColumn(name = "id_estudiante"),
        inverseJoinColumns = @JoinColumn(name = "id_solucion")
    )
    private List<Soluciones> soluciones;
}
