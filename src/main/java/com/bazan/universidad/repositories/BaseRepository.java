package com.bazan.universidad.repositories;

import com.bazan.universidad.entities.Base;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.io.Serializable;

/**
 * Repositorio base genérico para todas las entidades del sistema.
 * <p>
 * Extiende {@link JpaRepository} para proveer automáticamente operaciones
 * CRUD estándar (crear, leer, actualizar, eliminar) sin necesidad de
 * implementación adicional. Al estar anotado con {@code @NoRepositoryBean},
 * Spring no crea una instancia directa de esta interfaz, sino que es
 * utilizada como base para los repositorios concretos.
 * </p>
 *
 * @param <E>  tipo de la entidad, debe extender {@link Base}
 * @param <ID> tipo del identificador de la entidad
 *
 * @author Bazan Sofia
 * @version 1.0
 * @see Base
 */
@NoRepositoryBean
public interface BaseRepository<E extends Base, ID extends Serializable> extends JpaRepository<E, ID> {
}
