package com.crud.models;

/**
 * Interfaz para entidades identificables.
 * Facilita el acceso al ID sin usar reflexión.
 */
public interface Identifiable {
    /**
     * Obtiene el ID de la entidad.
     */
    Long getId();

    /**
     * Establece el ID de la entidad.
     */
    void setId(Long id);
}
