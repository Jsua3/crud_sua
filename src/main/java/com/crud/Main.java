package com.crud;

import com.crud.ui.ConsoleUI;

/**
 * Clase principal de la aplicación CRUD.
 */
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("🚀 Iniciando CRUD de Productos...\n");
            ConsoleUI ui = new ConsoleUI();
            ui.start();
        } catch (Exception e) {
            System.err.println("❌ Error fatal: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
