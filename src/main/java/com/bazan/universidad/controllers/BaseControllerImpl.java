package com.bazan.universidad.controllers;

import com.bazan.universidad.entities.Base;
import com.bazan.universidad.services.BaseServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;

/**
 * Implementación base genérica de los controladores REST del sistema.
 * <p>
 * Provee los endpoints CRUD estándar para cualquier entidad que extienda
 * {@link Base}. Cada controlador concreto solo necesita indicar la ruta
 * con {@code @RequestMapping} y heredar de esta clase.
 * </p>
 * <p>
 * Todos los endpoints devuelven {@link ResponseEntity} con el código HTTP
 * apropiado y el cuerpo en formato JSON.
 * </p>
 *
 * @param <E> tipo de la entidad
 * @param <S> tipo del servicio asociado a la entidad
 *
 * @author Bazan Sofia
 * @version 1.0
 * @see BaseController
 * @see BaseServiceImpl
 */
public abstract class BaseControllerImpl<E extends Base, S extends BaseServiceImpl<E, Long>>
        implements BaseController<E, Long> {

    /** Servicio inyectado automáticamente por Spring para esta entidad. */
    @Autowired
    protected S servicio;

    /**
     * Retorna todas las entidades en una lista JSON.
     *
     * @return {@code 200 OK} con la lista, o {@code 404} si hay error
     */
    @GetMapping("")
    public ResponseEntity<?> getAll() {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(servicio.findAll());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("{\"error\":\"Error al obtener los datos.\"}");
        }
    }

    /**
     * Retorna las entidades de forma paginada.
     *
     * @param pageable parámetros de paginación (page, size, sort)
     * @return {@code 200 OK} con la página de resultados, o {@code 404} si hay error
     */
    @GetMapping("/paged")
    public ResponseEntity<?> getAll(Pageable pageable) {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(servicio.findAll(pageable));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("{\"error\":\"Error al obtener los datos.\"}");
        }
    }

    /**
     * Busca y retorna una entidad por su ID.
     *
     * @param id identificador de la entidad
     * @return {@code 200 OK} con la entidad, o {@code 404} si no existe
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getOne(@PathVariable Long id) {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(servicio.findById(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("{\"error\":\"Entidad no encontrada.\"}");
        }
    }

    /**
     * Crea y persiste una nueva entidad.
     * El cuerpo de la request es validado con Bean Validation antes de persistir.
     *
     * @param entity entidad a crear, recibida en el cuerpo JSON de la request
     * @return {@code 201 CREATED} con la entidad creada, o {@code 400} si hay error de validación
     */
    @PostMapping("")
    public ResponseEntity<?> save(@Valid @RequestBody E entity) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(servicio.save(entity));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("{\"error\":\"Error al guardar la entidad.\"}");
        }
    }

    /**
     * Actualiza una entidad existente por su ID.
     *
     * @param id     identificador de la entidad a actualizar
     * @param entity nuevos datos de la entidad, recibidos en el cuerpo JSON
     * @return {@code 200 OK} con la entidad actualizada, o {@code 400} si hay error
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody E entity) {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(servicio.update(id, entity));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("{\"error\":\"Error al actualizar la entidad.\"}");
        }
    }

    /**
     * Elimina una entidad por su ID.
     *
     * @param id identificador de la entidad a eliminar
     * @return {@code 204 NO CONTENT} si fue eliminada, o {@code 400} si hay error
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(servicio.delete(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("{\"error\":\"Error al eliminar la entidad.\"}");
        }
    }
}
