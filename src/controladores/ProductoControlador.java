package controladores;

import modelo.Alimento;
import modelo.ProductoModelo;
import servicios.ServiciosProducto;
import utils.InputUtils;

import javax.swing.*;

/**
 * Controlador: conecta la vista (JOptionPane) con los servicios.
 */
public class ProductoControlador {
    private ServiciosProducto servicio;

    public ProductoControlador() {
        servicio = new ServiciosProducto();
    }

    // Método principal: muestra el menú
    public void iniciar() {
        String opcion;
        do {
            opcion = JOptionPane.showInputDialog(
                    "=== MENÚ PRODUCTOS ===\n" +
                            "1. Agregar producto\n" +
                            "2. Listar productos\n" +
                            "3. Comprar producto\n" +
                            "4. Producto más caro\n" +
                            "5. Producto más barato\n" +
                            "6. Ticket final\n" +
                            "7. Salir\n" +
                            "Elige una opción:"
            );

            if (opcion == null) return; // si se cierra el diálogo, salir

            switch (opcion) {
                case "1":
                    agregarProducto();
                    break;
                case "2":
                    listarProductos();
                    break;
                case "3":
                    comprarProducto();
                    break;
                case "4":
                    mostrarProductoMasCaro();
                    break;
                case "5":
                    mostrarProductoMasBarato();
                    break;
                case "6":
                    mostrarTicket();
                    break;
                case "7":
                    JOptionPane.showMessageDialog(null, "¡Hasta luego!");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida");
            }
        } while (!"7".equals(opcion));
    }

    // Opción 1: Agregar producto
    private void agregarProducto() {
        String nombre = JOptionPane.showInputDialog("Nombre del producto:");
        double precio = InputUtils.pedirDouble("Precio del producto:");
        String caducidad = JOptionPane.showInputDialog("Fecha de caducidad (dd/mm/yyyy):");
        int stock = InputUtils.pedirEntero("Stock inicial:");

        ProductoModelo producto = new Alimento(nombre, precio, caducidad);
        servicio.agregarProducto(producto, stock);

        JOptionPane.showMessageDialog(null, "Producto agregado correctamente.");
    }

    // Opción 2: Listar productos
    private void listarProductos() {
        String lista = servicio.listarProductos();
        JOptionPane.showMessageDialog(null, lista);
    }

    // Opción 3: Comprar producto
    private void comprarProducto() {
        String nombre = JOptionPane.showInputDialog("Nombre del producto a comprar:");
        int cantidad = InputUtils.pedirEntero("Cantidad a comprar:");
        String resultado = servicio.comprar(nombre, cantidad);
        JOptionPane.showMessageDialog(null, resultado);
    }

    // Opción 4: Producto más caro
    private void mostrarProductoMasCaro() {
        ProductoModelo caro = servicio.productoMasCaro();
        if (caro != null) {
            JOptionPane.showMessageDialog(null, "Producto más caro:\n" + caro.mostrarDescripcion());
        } else {
            JOptionPane.showMessageDialog(null, "No hay productos registrados.");
        }
    }

    // Opción 5: Producto más barato
    private void mostrarProductoMasBarato() {
        ProductoModelo barato = servicio.productoMasBarato();
        if (barato != null) {
            JOptionPane.showMessageDialog(null, "Producto más barato:\n" + barato.mostrarDescripcion());
        } else {
            JOptionPane.showMessageDialog(null, "No hay productos registrados.");
        }
    }

    // Opción 6: Mostrar ticket final
    private void mostrarTicket() {
        String ticket = servicio.generarTicket();
        JOptionPane.showMessageDialog(null, ticket);
    }
}

