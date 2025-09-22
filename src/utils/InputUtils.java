package utils;

import javax.swing.*;

/**
 * Clase con utilidades para validar entradas de usuario.
 */
public class InputUtils {

    // Pide un número double con validación
    public static double pedirDouble(String mensaje) {
        while (true) {
            try {
                String input = JOptionPane.showInputDialog(mensaje);
                if (input == null) return 0; // si se cancela, devolver 0
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: ingresa un número válido.");
            }
        }
    }

    // Pide un número entero con validación
    public static int pedirEntero(String mensaje) {
        while (true) {
            try {
                String input = JOptionPane.showInputDialog(mensaje);
                if (input == null) return 0;
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: ingresa un número entero válido.");
            }
        }
    }
}
