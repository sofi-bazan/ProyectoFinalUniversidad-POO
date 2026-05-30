package com.bazan.universidad.entities;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

/**
 * Clase base para todas las entidades del sistema.
 * <p>
 * Provee el identificador único ({@code id}) que es heredado por todas
 * las entidades persistentes. Al estar anotada con {@code @MappedSuperclass},
 * no genera una tabla propia en la base de datos.
 * </p>
 *
 * @author Bazan Sofia
 * @version 1.0
 */
@MappedSuperclass
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Base implements Serializable {

    /**
     * Identificador único generado automáticamente por la base de datos.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
}
