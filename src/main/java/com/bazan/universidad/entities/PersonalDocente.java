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
 * Entidad que representa al Personal Docente del sistema.
 * <p>
 * Cada docente tiene conocimientos, experiencia y trayectoria registradas.
 * Un docente puede estar asociado a múltiples {@link Estudiante} a través
 * de una relación de muchos a muchos.
 * </p>
 *
 * @author Bazan Sofia
 * @version 1.0
 * @see Estudiante
 */
@Entity
@Table(name = "personaldocente")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PersonalDocente extends Base {

    /**
     * Descripción del conocimiento académico o técnico del docente.
     * Campo obligatorio.
     */
    @NotBlank(message = "El conocimiento del docente es obligatorio")
    @Column(name = "conocimiento", columnDefinition = "text")
    private String conocimiento;

    /**
     * Descripción de la experiencia profesional del docente.
     */
    @Column(name = "experiencia", columnDefinition = "text")
    private String experiencia;

    /**
     * Años de trayectoria del docente en el ámbito académico.
     * Debe ser un valor positivo.
     */
    @Min(value = 0, message = "La trayectoria no puede ser negativa")
    @Column(name = "trayectoria")
    private Integer trayectoria;

    /**
     * Lista de estudiantes a los que guía este docente.
     * Se ignora en la serialización JSON para evitar referencias circulares.
     */
    @JsonIgnore
    @ManyToMany(mappedBy = "personalDocentes")
    private List<Estudiante> estudiantes;
}
