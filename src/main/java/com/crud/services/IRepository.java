package com.crud.services;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * Interfaz genérica para operaciones CRUD.
 *
 * @param <T> Tipo de entidad
 * @param <ID> Tipo de ID
 */
public interface IRepository<T, ID> {
    /**
     * Guarda una entidad.
     *
     * @param entity Entidad a guardar
     * @return Entidad guardada
     */
    T save(T entity);

    /**
     * Obtiene una entidad por ID.
     *
     * @param id ID de la entidad
     * @return Optional con la entidad si existe
     */
    Optional<T> findById(ID id);

    /**
     * Obtiene todas las entidades.
     *
     * @return Lista de todas las entidades
     */
    List<T> findAll();

    /**
     * Actualiza una entidad.
     *
     * @param entity Entidad a actualizar
     * @return Entidad actualizada
     */
    T update(T entity);

    /**
     * Elimina una entidad por ID.
     *
     * @param id ID de la entidad a eliminar
     * @return true si se eliminó, false en caso contrario
     */
    boolean deleteById(ID id);

    /**
     * Obtiene el total de entidades.
     *
     * @return Total de entidades
     */
    long count();

    /**
     * Verifica si existe una entidad con el ID especificado.
     *
     * @param id ID a verificar
     * @return true si existe, false en caso contrario
     */
    boolean existsById(ID id);

    /**
     * Obtiene una lista filtrada por predicado.
     *
     * @param predicate Predicado para filtrar
     * @return Lista filtrada
     */
    List<T> findAllFiltered(Predicate<T> predicate);
}
