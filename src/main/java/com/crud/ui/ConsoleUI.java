package com.crud.ui;

import com.crud.models.Product;
import com.crud.services.ProductService;
import com.crud.utils.InputValidator;
import java.util.List;
import java.util.Optional;

/**
 * Interfaz de usuario para la consola del CRUD.
 */
public class ConsoleUI {
    private final ProductService productService;
    private boolean running = true;

    public ConsoleUI() {
        this.productService = new ProductService();
    }

    /**
     * Inicia la aplicación.
     */
    public void start() {
        while (running) {
            InputValidator.clearScreen();
            showMainMenu();
        }
        InputValidator.close();
    }

    /**
     * Muestra el menú principal.
     */
    private void showMainMenu() {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║        📦 CRUD DE PRODUCTOS - MENÚ PRINCIPAL 📦            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("   [1] ➕ Crear nuevo producto");
        System.out.println("   [2] 👁️  Ver todos los productos");
        System.out.println("   [3] 🔍 Buscar producto por ID");
        System.out.println("   [4] 📝 Actualizar producto");
        System.out.println("   [5] 🗑️  Eliminar producto");
        System.out.println("   [6] 🔎 Búsqueda avanzada");
        System.out.println("   [7] 📊 Reportes");
        System.out.println("   [0] ❌ Salir");
        System.out.println();

        int choice = InputValidator.readInt("Seleccione una opción (0-7): ");

        switch (choice) {
            case 1:
                createProductMenu();
                break;
            case 2:
                viewAllProducts();
                break;
            case 3:
                searchProductById();
                break;
            case 4:
                updateProductMenu();
                break;
            case 5:
                deleteProductMenu();
                break;
            case 6: b b b
                advancedSearchMenu();
                break;
            case 7:
                reportsMenu();
                break;
            case 0:
                running = false;
                System.out.println("\n✅ ¡Hasta luego!");
                break;
            default:
                System.out.println("\n❌ Opción inválida. Por favor, intente nuevamente.");
                InputValidator.pause();
        }
    }

    /**
     * Menú para crear un nuevo producto.
     */
    private void createProductMenu() {
        InputValidator.clearScreen();
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║               ➕ CREAR NUEVO PRODUCTO ➕                   ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        try {
            String name = InputValidator.readString("Nombre del producto: ");
            String description = InputValidator.readStringOptional("Descripción (opcional): ");
            double price = InputValidator.readDouble("Precio: $");
            int quantity = InputValidator.readInt("Cantidad en stock: ");

            Product newProduct = productService.createProduct(name, description, price, quantity);
            System.out.println("\n✅ Producto creado exitosamente!");
            System.out.println(newProduct);
        } catch (IllegalArgumentException e) {
            System.out.println("\n❌ Error: " + e.getMessage());
        }

        InputValidator.pause();
    }

    /**
     * Ver todos los productos.
     */
    private void viewAllProducts() {
        InputValidator.clearScreen();
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║             👁️  LISTADO DE TODOS LOS PRODUCTOS 👁️         ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        List<Product> products = productService.getAllProducts();

        if (products.isEmpty()) {
            System.out.println("📭 No hay productos registrados.");
        } else {
            System.out.println("Total de productos: " + products.size() + "\n");
            products.forEach(p -> System.out.println("  • " + p));
        }

        InputValidator.pause();
    }

    /**
     * Buscar producto por ID.
     */
    private void searchProductById() {
        InputValidator.clearScreen();
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║            🔍 BUSCAR PRODUCTO POR ID 🔍                   ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        long id = InputValidator.readLong("Ingrese el ID del producto: ");
        Optional<Product> product = productService.getProductById(id);

        if (product.isPresent()) {
            System.out.println("\n✅ Producto encontrado:");
            System.out.println("  " + product.get());
        } else {
            System.out.println("\n❌ No se encontró producto con ID: " + id);
        }

        InputValidator.pause();
    }

    /**
     * Menú para actualizar un producto.
     */
    private void updateProductMenu() {
        InputValidator.clearScreen();
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                 📝 ACTUALIZAR PRODUCTO 📝                  ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        try {
            long id = InputValidator.readLong("Ingrese el ID del producto a actualizar: ");

            Optional<Product> product = productService.getProductById(id);
            if (product.isEmpty()) {
                System.out.println("❌ Producto no encontrado.");
                InputValidator.pause();
                return;
            }

            Product existingProduct = product.get();
            System.out.println("\n📋 Producto actual:");
            System.out.println("  " + existingProduct);

            System.out.println("\n📝 Ingrese los nuevos datos (deje en blanco para no cambiar):\n");

            String name = InputValidator.readStringOptional("Nuevo nombre: ");
            String description = InputValidator.readStringOptional("Nueva descripción: ");
            String priceStr = InputValidator.readStringOptional("Nuevo precio: $");
            String quantityStr = InputValidator.readStringOptional("Nueva cantidad: ");

            double price = priceStr.isEmpty() ? -1 : Double.parseDouble(priceStr);
            int quantity = quantityStr.isEmpty() ? -1 : Integer.parseInt(quantityStr);

            Product updated = productService.updateProduct(id, name, description, price, quantity);
            System.out.println("\n✅ Producto actualizado exitosamente!");
            System.out.println("  " + updated);
        } catch (NumberFormatException e) {
            System.out.println("\n❌ Formato de número inválido.");
        } catch (IllegalArgumentException e) {
            System.out.println("\n❌ Error: " + e.getMessage());
        }

        InputValidator.pause();
    }

    /**
     * Menú para eliminar un producto.
     */
    private void deleteProductMenu() {
        InputValidator.clearScreen();
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                  🗑️  ELIMINAR PRODUCTO 🗑️                 ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        long id = InputValidator.readLong("Ingrese el ID del producto a eliminar: ");
        Optional<Product> product = productService.getProductById(id);

        if (product.isEmpty()) {
            System.out.println("❌ Producto no encontrado.");
            InputValidator.pause();
            return;
        }

        System.out.println("\n📋 Producto a eliminar:");
        System.out.println("  " + product.get());

        if (InputValidator.readConfirmation("\n¿Está seguro de que desea eliminar este producto?")) {
            boolean deleted = productService.deleteProduct(id);
            if (deleted) {
                System.out.println("✅ Producto eliminado exitosamente.");
            } else {
                System.out.println("❌ Error al eliminar el producto.");
            }
        } else {
            System.out.println("❌ Operación cancelada.");
        }

        InputValidator.pause();
    }

    /**
     * Menú de búsqueda avanzada.
     */
    private void advancedSearchMenu() {
        InputValidator.clearScreen();
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              🔎 BÚSQUEDA AVANZADA 🔎                     ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("   [1] 🔍 Buscar por nombre");
        System.out.println("   [2] 💰 Buscar por rango de precio");
        System.out.println("   [0] ↩️  Volver al menú principal");
        System.out.println();

        int choice = InputValidator.readInt("Seleccione una opción (0-2): ");

        switch (choice) {
            case 1:
                searchByName();
                break;
            case 2:
                searchByPriceRange();
                break;
            case 0:
                break;
            default:
                System.out.println("❌ Opción inválida.");
        }

        InputValidator.pause();
    }

    /**
     * Buscar por nombre.
     */
    private void searchByName() {
        InputValidator.clearScreen();
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║            🔍 BUSCAR PRODUCTO POR NOMBRE 🔍              ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        String name = InputValidator.readString("Ingrese el nombre a buscar: ");
        List<Product> results = productService.searchByName(name);

        if (results.isEmpty()) {
            System.out.println("📭 No se encontraron productos con ese nombre.");
        } else {
            System.out.println("\n✅ Se encontraron " + results.size() + " producto(s):\n");
            results.forEach(p -> System.out.println("  • " + p));
        }
    }

    /**
     * Buscar por rango de precio.
     */
    private void searchByPriceRange() {
        InputValidator.clearScreen();
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║          💰 BUSCAR POR RANGO DE PRECIO 💰                ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        double minPrice = InputValidator.readDouble("Precio mínimo: $");
        double maxPrice = InputValidator.readDouble("Precio máximo: $");

        if (minPrice > maxPrice) {
            System.out.println("❌ El precio mínimo no puede ser mayor al máximo.");
            return;
        }

        List<Product> results = productService.searchByPriceRange(minPrice, maxPrice);

        if (results.isEmpty()) {
            System.out.println("📭 No se encontraron productos en ese rango de precio.");
        } else {
            System.out.println("\n✅ Se encontraron " + results.size() + " producto(s):\n");
            results.forEach(p -> System.out.println("  • " + p));
        }
    }

    /**
     * Menú de reportes.
     */
    private void reportsMenu() {
        InputValidator.clearScreen();
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                    📊 REPORTES 📊                        ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println();

        long totalProducts = productService.getTotalProducts();
        System.out.println("   📦 Total de productos: " + totalProducts);

        if (totalProducts > 0) {
            double inventoryValue = productService.getTotalInventoryValue();
            System.out.println("   💵 Valor total del inventario: $" + String.format("%.2f", inventoryValue));

            Optional<Product> mostExpensive = productService.getMostExpensiveProduct();
            if (mostExpensive.isPresent()) {
                System.out.println("\n   💎 Producto más caro:");
                System.out.println("      " + mostExpensive.get());
            }

            Optional<Product> mostStock = productService.getProductWithMostStock();
            if (mostStock.isPresent()) {
                System.out.println("\n   📈 Producto con más stock:");
                System.out.println("      " + mostStock.get());
            }
        } else {
            System.out.println("\n   📭 No hay productos para mostrar.");
        }

        System.out.println();
        InputValidator.pause();
    }
}
