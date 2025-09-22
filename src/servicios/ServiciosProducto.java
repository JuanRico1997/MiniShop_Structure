package servicios;

import modelo.ProductoModelo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ServiciosProducto {

    private Map<ProductoModelo, Integer> inventario;
    private List<ProductoModelo> listaProductos;
    private List<Double> listaPrecios;
    private List<ProductoModelo> compras;

    public ServiciosProducto() {
        inventario = new HashMap<>();
        listaProductos = new ArrayList<>();
        listaPrecios = new ArrayList<>();
        compras = new ArrayList<>();
    }

    // Agregar producto con stock
    public void agregarProducto(ProductoModelo producto, int stock) {

        inventario.put(producto, stock);
        listaProductos.add(producto);
        listaPrecios.add(producto.getPrecio());
    }

    //Listar productos con precios y stock

    public String listarProductos() {
        StringBuilder lista = new StringBuilder("PRODUCTOS DISPONIBLES:\n");
        for (int i = 0; i < listaProductos.size(); i++) {
            ProductoModelo p = listaProductos.get(i);
            double precio = listaPrecios.get(i);
            int stock = inventario.getOrDefault(p, 0);

            lista.append((i + 1)).append(". ")
                    .append(p.mostrarDescripcion())
                    .append(" | Precio: $").append(precio)
                    .append(" | Stock: ").append(stock).append("\n");
        }
        return lista.toString();
    }


    // Comprar producto por nombre
    public String comprar(String nombre, int cantidad) {
        for (ProductoModelo p : listaProductos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                int stock = inventario.getOrDefault(p, 0);
                if (stock >= cantidad) {
                    inventario.put(p, stock - cantidad);
                    for (int i = 0; i < cantidad; i++) {
                        compras.add(p);
                    }
                    return "Compra realizada: " + cantidad + " x " + p.getNombre();
                } else {
                    return "Stock insuficiente. Solo quedan: " + stock;
                }
            }
        }
        return "Producto no encontrado.";
    }

    // Producto más caro
    public ProductoModelo productoMasCaro() {
        if (listaProductos.isEmpty()) return null;
        int indice = 0;
        double maxPrecio = listaPrecios.get(0);
        for (int i = 1; i < listaPrecios.size(); i++) {
            if (listaPrecios.get(i) > maxPrecio) {
                maxPrecio = listaPrecios.get(i);
                indice = i;
            }
        }
        return listaProductos.get(indice);
    }

    // Producto más barato
    public ProductoModelo productoMasBarato() {
        if (listaProductos.isEmpty()) return null;
        int indice = 0;
        double minPrecio = listaPrecios.get(0);
        for (int i = 1; i < listaPrecios.size(); i++) {
            if (listaPrecios.get(i) < minPrecio) {
                minPrecio = listaPrecios.get(i);
                indice = i;
            }
        }
        return listaProductos.get(indice);
    }

    // Generar ticket final
    public String generarTicket() {
        if (compras.isEmpty()) {
            return "No se han realizado compras.";
        }

        StringBuilder ticket = new StringBuilder("=== TICKET DE COMPRA ===\n");
        double total = 0;

        Map<String, Integer> conteo = new HashMap<>();
        for (ProductoModelo p : compras) {
            conteo.put(p.getNombre(), conteo.getOrDefault(p.getNombre(), 0) + 1);
            total += p.getPrecio();
        }

        for (Map.Entry<String, Integer> entry : conteo.entrySet()) {
            String nombre = entry.getKey();
            int cantidad = entry.getValue();
            double precioUnitario = 0;

            // Buscar el precio en listaPrecios
            for (int i = 0; i < listaProductos.size(); i++) {
                if (listaProductos.get(i).getNombre().equalsIgnoreCase(nombre)) {
                    precioUnitario = listaPrecios.get(i);
                    break;
                }
            }

            ticket.append(cantidad)
                    .append(" x ").append(nombre)
                    .append(" @ ").append(precioUnitario)
                    .append(" = ").append(cantidad * precioUnitario)
                    .append("\n");
        }

        ticket.append("---------------------\n");
        ticket.append("TOTAL: $").append(total).append("\n");
        ticket.append("=====================\n");

        return ticket.toString();
    }


}

