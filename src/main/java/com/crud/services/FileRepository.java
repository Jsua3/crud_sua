package com.crud.services;

import com.crud.models.Identifiable;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * Implementación genérica de repositorio con persistencia en archivos serializados.
 *
 * @param <T> Tipo de entidad
 * @param <ID> Tipo de ID
 */
public class FileRepository<T extends Serializable & Identifiable, ID> implements IRepository<T, ID> {
    private static final String DATA_DIR = "data";
    private final String fileName;
    private final Map<ID, T> cache;
    private final Path filePath;

    public FileRepository(String fileName) {
        this.fileName = fileName;
        this.cache = new ConcurrentHashMap<>();

        // Crear directorio si no existe
        try {
            Files.createDirectories(Paths.get(DATA_DIR));
        } catch (IOException e) {
            System.err.println("Error al crear el directorio de datos: " + e.getMessage());
        }

        this.filePath = Paths.get(DATA_DIR, fileName + ".dat");
        loadFromFile();
    }

    /**
     * Guarda una entidad en memoria y en archivo.
     */
    @Override
    public T save(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("La entidad no puede ser nula");
        }

        try {
            // Obtener el ID de forma segura usando la interfaz Identifiable
            @SuppressWarnings("unchecked")
            ID id = (ID) entity.getId();

            if (id != null) {
                cache.put(id, entity);
                saveToFile();
            }

            return entity;
        } catch (ClassCastException e) {
            throw new RuntimeException("Error al guardar la entidad (tipo incompatible): " + e.getMessage(), e);
        }
    }

    /**
     * Busca una entidad por ID.
     */
    @Override
    public Optional<T> findById(ID id) {
        return Optional.ofNullable(cache.get(id));
    }

    /**
     * Obtiene todas las entidades.
     */
    @Override
    public List<T> findAll() {
        return new ArrayList<>(cache.values());
    }

    /**
     * Actualiza una entidad.
     */
    @Override
    public T update(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("La entidad no puede ser nula");
        }
        return save(entity);
    }

    /**
     * Elimina una entidad por ID.
     */
    @Override
    public boolean deleteById(ID id) {
        boolean removed = cache.remove(id) != null;
        if (removed) {
            saveToFile();
        }
        return removed;
    }

    /**
     * Obtiene el total de entidades.
     */
    @Override
    public long count() {
        return cache.size();
    }

    /**
     * Verifica si existe una entidad con el ID.
     */
    @Override
    public boolean existsById(ID id) {
        return cache.containsKey(id);
    }

    /**
     * Guarda todos los datos al archivo.
     */
    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                Files.newOutputStream(filePath))) {
            oos.writeObject(new HashMap<>(cache));
        } catch (IOException e) {
            System.err.println("Error al guardar los datos en archivo: " + e.getMessage());
        }
    }

    /**
     * Carga todos los datos del archivo.
     */
    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        if (Files.exists(filePath)) {
            try (ObjectInputStream ois = new ObjectInputStream(
                    Files.newInputStream(filePath))) {
                Map<ID, T> loaded = (Map<ID, T>) ois.readObject();
                cache.putAll(loaded);
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Error al cargar los datos del archivo: " + e.getMessage());
            }
        }
    }

    /**
     * Limpia todos los datos.
     */
    public void deleteAll() {
        cache.clear();
        saveToFile();
    }

    /**
     * Obtiene una lista ordenada por un comparador.
     */
    public List<T> findAllSorted(Comparator<T> comparator) {
        return cache.values().stream()
                .sorted(comparator)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene una lista filtrada.
     */
    @Override
    public List<T> findAllFiltered(java.util.function.Predicate<T> predicate) {
        return cache.values().stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }
}
