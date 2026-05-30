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
 * Entidad que representa una Universidad dentro del sistema.
 * <p>
 * Contiene información institucional como nombre, carreras disponibles
 * y si es de carácter público o privado. Una universidad puede tener
 * múltiples {@link Estudiante} asociados.
 * </p>
 *
 * @author Bazan Sofia
 * @version 1.0
 * @see Estudiante
 */
@Entity
@Table(name = "universidad")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Universidad extends Base {

    /**
     * Nombre o denominación principal de la universidad.
     * Campo obligatorio, no puede estar vacío.
     */
    @NotBlank(message = "El nombre de la universidad es obligatorio")
    @Column(name = "cuna_del_conocimiento", nullable = false)
    private String cunaDelConocimiento;

    /**
     * Descripción de las carreras que ofrece la universidad.
     */
    @Column(name = "diferentes_carreras", columnDefinition = "text")
    private String diferentesCarreras;

    /**
     * Indica si la universidad es de gestión privada.
     */
    @Column(name = "es_privada")
    private Boolean esPrivada;

    /**
     * Indica si la universidad es de gestión pública.
     */
    @Column(name = "es_publica")
    private Boolean esPublica;

    /**
     * Lista de estudiantes inscriptos en esta universidad.
     * Se ignora en la serialización JSON para evitar referencias circulares.
     */
    @JsonIgnore
    @OneToMany(mappedBy = "universidad", cascade = CascadeType.ALL)
    private List<Estudiante> estudiantes;
}
