package com.crud.models;

import java.io.Serializable;

/**
 * Clase base para todas las entidades del CRUD.
 * Implementa Serializable para poder persistir los objetos en archivos.
 */
public abstract class Entity implements Serializable, Identifiable {
    private static final long serialVersionUID = 1L;

    protected Long id;

    public Entity() {
    }

    public Entity(Long id) {
        this.id = id;
    }

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Entity entity = (Entity) o;
        return id != null && id.equals(entity.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}
