package com.crud.services;

import com.crud.models.Product;
import java.util.List;
import java.util.Optional;

/**
 * Servicio de lógica de negocio para Productos.
 */
public class ProductService {
    private final IRepository<Product, Long> repository;
    private long nextId = 1;

    public ProductService() {
        this.repository = new FileRepository<>("products");
        initializeNextId();
    }

    /**
     * Inicializa el siguiente ID disponible.
     */
    private void initializeNextId() {
        if (repository.count() > 0) {
            nextId = repository.findAll().stream()
                    .map(Product::getId)
                    .max(Long::compareTo)
                    .orElse(0L) + 1;
        }
    }

    /**
     * Crea un nuevo producto.
     */
    public Product createProduct(String name, String description, double price, int quantity) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío");
        }
        if (price < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }

        Product product = new Product(nextId++, name, description, price, quantity);
        return repository.save(product);
    }

    /**
     * Obtiene un producto por ID.
     */
    public Optional<Product> getProductById(Long id) {
        return repository.findById(id);
    }

    /**
     * Obtiene todos los productos.
     */
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    /**
     * Actualiza un producto.
     */
    public Product updateProduct(Long id, String name, String description, double price, int quantity) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado con ID: " + id));

        if (name != null && !name.trim().isEmpty()) {
            product.setName(name);
        }
        if (description != null && !description.trim().isEmpty()) {
            product.setDescription(description);
        }
        if (price >= 0) {
            product.setPrice(price);
        }
        if (quantity >= 0) {
            product.setQuantity(quantity);
        }

        return repository.update(product);
    }

    /**
     * Elimina un producto por ID.
     */
    public boolean deleteProduct(Long id) {
        return repository.deleteById(id);
    }

    /**
     * Busca productos por nombre (búsqueda parcial).
     */
    public List<Product> searchByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return getAllProducts();
        }
        return repository.findAllFiltered(p ->
            p.getName().toLowerCase().contains(name.toLowerCase())
        );
    }

    /**
     * Busca productos por rango de precio.
     */
    public List<Product> searchByPriceRange(double minPrice, double maxPrice) {
        return repository.findAllFiltered(p ->
            p.getPrice() >= minPrice && p.getPrice() <= maxPrice
        );
    }

    /**
     * Obtiene el total de productos.
     */
    public long getTotalProducts() {
        return repository.count();
    }

    /**
     * Calcula el valor total del inventario.
     */
    public double getTotalInventoryValue() {
        return repository.findAll().stream()
                .mapToDouble(p -> p.getPrice() * p.getQuantity())
                .sum();
    }

    /**
     * Obtiene el producto más caro.
     */
    public Optional<Product> getMostExpensiveProduct() {
        return repository.findAll().stream()
                .max((p1, p2) -> Double.compare(p1.getPrice(), p2.getPrice()));
    }

    /**
     * Obtiene el producto con más stock.
     */
    public Optional<Product> getProductWithMostStock() {
        return repository.findAll().stream()
                .max((p1, p2) -> Integer.compare(p1.getQuantity(), p2.getQuantity()));
    }
}
