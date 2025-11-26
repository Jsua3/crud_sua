package com.crud.utils;

import java.util.Scanner;

/**
 * Utilidad para validar entrada del usuario.
 */
public class InputValidator {
    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Lee un número entero del usuario.
     */
    public static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("❌ Por favor, ingrese un número entero válido.");
            }
        }
    }

    /**
     * Lee un número largo del usuario.
     */
    public static long readLong(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.println("❌ Por favor, ingrese un número válido.");
            }
        }
    }

    /**
     * Lee un número decimal del usuario.
     */
    public static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                double value = Double.parseDouble(input);
                if (value < 0) {
                    System.out.println("❌ Por favor, ingrese un número positivo.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("❌ Por favor, ingrese un número válido.");
            }
        }
    }

    /**
     * Lee una cadena de texto del usuario.
     */
    public static String readString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("❌ Por favor, ingrese un texto válido (no puede estar vacío).");
        }
    }

    /**
     * Lee una cadena de texto opcional.
     */
    public static String readStringOptional(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /**
     * Lee una confirmación sí/no del usuario.
     */
    public static boolean readConfirmation(String prompt) {
        while (true) {
            System.out.print(prompt + " (s/n): ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("s") || input.equals("si") || input.equals("sí")) {
                return true;
            } else if (input.equals("n") || input.equals("no")) {
                return false;
            } else {
                System.out.println("❌ Por favor, ingrese 's' o 'n'.");
            }
        }
    }

    /**
     * Pausa la ejecución hasta que el usuario presione Enter.
     */
    public static void pause() {
        System.out.println("\nPresione Enter para continuar...");
        scanner.nextLine();
    }

    /**
     * Limpia la pantalla (intenta limpiar la consola).
     */
    public static void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }

    public static void close() {
        scanner.close();
    }
}
