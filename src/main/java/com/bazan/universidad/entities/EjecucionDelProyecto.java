package com.bazan.universidad.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entidad que representa la Ejecución de un Proyecto de Grado.
 * <p>
 * Registra el estado de finalización del proyecto y los recursos disponibles
 * durante su ejecución. Está relacionada con un {@link ProyectoDeGrado}
 * y con los {@link Resultados} obtenidos.
 * </p>
 *
 * @author Bazan Sofia
 * @version 1.0
 * @see ProyectoDeGrado
 * @see Resultados
 */
@Entity
@Table(name = "ejecuciondelproyecto")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EjecucionDelProyecto extends Base {

    /**
     * Descripción del estado de finalización del proyecto de grado.
     */
    @Column(name = "proyecto_de_grado_terminado")
    private String proyectoDeGradoTerminado;

    /**
     * Cantidad de recursos disponibles para la ejecución del proyecto.
     * Debe ser un valor positivo.
     */
    @Min(value = 0, message = "Los recursos disponibles no pueden ser negativos")
    @Column(name = "recursos_disponibles")
    private Integer recursosDisponibles;

    /**
     * Resultado obtenido al finalizar esta ejecución del proyecto.
     */
    @ManyToOne
    @JoinColumn(name = "id_resultado")
    private Resultados resultado;

    /**
     * Proyecto de grado al que corresponde esta ejecución.
     */
    @ManyToOne
    @JoinColumn(name = "id_proyecto")
    private ProyectoDeGrado proyecto;
}
