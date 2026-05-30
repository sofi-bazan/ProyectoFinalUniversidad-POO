package com.bazan.universidad.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

/**
 * Entidad que representa los Resultados obtenidos tras la ejecución de un proyecto.
 * <p>
 * Registra la implementación finalizada, los efectos (positivos y negativos)
 * y las medidas de satisfacción obtenidas. Un resultado puede estar asociado
 * a múltiples {@link EjecucionDelProyecto}.
 * </p>
 *
 * @author Bazan Sofia
 * @version 1.0
 * @see EjecucionDelProyecto
 */
@Entity
@Table(name = "resultados")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Resultados extends Base {

    /**
     * Descripción del estado final de la implementación del proyecto.
     */
    @Column(name = "implementacion_finalizada", columnDefinition = "text")
    private String implementacionFinalizada;

    /**
     * Valor numérico que mide los efectos positivos y negativos del proyecto.
     * Debe estar entre 0 y 10.
     */
    @Min(value = 0, message = "Los efectos deben ser un valor entre 0 y 10")
    @Max(value = 10, message = "Los efectos deben ser un valor entre 0 y 10")
    @Column(name = "efectos_positivos_y_negativos")
    private Integer efectosPositivosYNegativos;

    /**
     * Valor numérico que representa las medidas de satisfacción alcanzadas.
     * Debe estar entre 0 y 10.
     */
    @Min(value = 0, message = "Las medidas de satisfacción deben ser un valor entre 0 y 10")
    @Max(value = 10, message = "Las medidas de satisfacción deben ser un valor entre 0 y 10")
    @Column(name = "medidas_de_satisfaccion")
    private Integer medidasDeSatisfaccion;

    /**
     * Ejecuciones de proyecto que produjeron este resultado.
     * Se ignora en la serialización JSON para evitar referencias circulares.
     */
    @JsonIgnore
    @OneToMany(mappedBy = "resultado")
    private List<EjecucionDelProyecto> ejecuciones;
}
