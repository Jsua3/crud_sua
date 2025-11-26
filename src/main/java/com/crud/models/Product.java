package com.crud.models;

/**
 * Entidad Product - Ejemplo de implementación de Entity.
 */
public class Product extends Entity {
    private static final long serialVersionUID = 1L;

    private String name;
    private String description;
    private double price;
    private int quantity;

    public Product() {
        super();
    }

    public Product(Long id, String name, String description, double price, int quantity) {
        super(id);
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters y Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %d | Nombre: %s | Descripción: %s | Precio: $%.2f | Cantidad: %d",
                getId(), name, description, price, quantity
        );
    }
}
