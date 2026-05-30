package com.bazan.universidad.services;

import com.bazan.universidad.entities.Base;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.io.Serializable;
import java.util.List;

/**
 * Interfaz de servicio base genérica para todas las entidades del sistema.
 * <p>
 * Define el contrato de operaciones CRUD que deben implementar todos
 * los servicios. Al ser genérica, evita duplicar código entre entidades.
 * </p>
 *
 * @param <E>  tipo de la entidad, debe extender {@link Base}
 * @param <ID> tipo del identificador de la entidad
 *
 * @author Bazan Sofia
 * @version 1.0
 * @see BaseServiceImpl
 */
public interface BaseService<E extends Base, ID extends Serializable> {

    /**
     * Recupera todas las entidades almacenadas en la base de datos.
     *
     * @return lista con todas las entidades encontradas
     * @throws Exception si ocurre un error al acceder a la base de datos
     */
    List<E> findAll() throws Exception;

    /**
     * Recupera las entidades en formato paginado.
     *
     * @param pageable configuración de paginación y ordenamiento
     * @return página con las entidades encontradas
     * @throws Exception si ocurre un error al acceder a la base de datos
     */
    Page<E> findAll(Pageable pageable) throws Exception;

    /**
     * Busca una entidad por su identificador único.
     *
     * @param id identificador de la entidad a buscar
     * @return la entidad encontrada
     * @throws Exception si la entidad no existe o hay error en la base de datos
     */
    E findById(ID id) throws Exception;

    /**
     * Persiste una nueva entidad en la base de datos.
     *
     * @param entity entidad a guardar
     * @return la entidad guardada con su ID asignado
     * @throws Exception si ocurre un error al guardar
     */
    E save(E entity) throws Exception;

    /**
     * Actualiza una entidad existente en la base de datos.
     *
     * @param id     identificador de la entidad a actualizar
     * @param entity entidad con los nuevos datos
     * @return la entidad actualizada
     * @throws Exception si la entidad no existe o hay error al actualizar
     */
    E update(ID id, E entity) throws Exception;

    /**
     * Elimina una entidad de la base de datos por su identificador.
     *
     * @param id identificador de la entidad a eliminar
     * @return {@code true} si fue eliminada exitosamente
     * @throws Exception si la entidad no existe o hay error al eliminar
     */
    boolean delete(ID id) throws Exception;
}
