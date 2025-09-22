package modelo;
import javax.swing.JOptionPane;
import java.sql.Array;
import java.util.ArrayList;
import java.util.HashMap;

public abstract class ProductoModelo {

    private String nombre;
    private double precio;

    public ProductoModelo(String nombre, double precio) {
        this.precio = precio;
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public abstract String mostrarDescripcion();












    //    //Constructor
//    public ProductoModelo(){
//        productos = new ArrayList<>();
//        precios = new double[10];
//        stock = new HashMap<>();
//    }
//
//    public ArrayList<String> getProductos() {
//        return productos;
//    }
//
//    public void setProductos(ArrayList<String> productos) {
//        this.productos = productos;
//    }
//
//    public double[] getPrecios() {
//        return precios;
//    }
//
//    public void setPrecios(double[] precios) {
//        this.precios = precios;
//    }
//
//    public HashMap<String, Integer> getStock() {
//        return stock;
//    }
//
//    public void setStock(HashMap<String, Integer> stock) {
//        this.stock = stock;
//    }
//
//    public HashMap<String, Integer> getCarrito() {
//        return carrito;
//    }
//
//    public void setCarrito(HashMap<String, Integer> carrito) {
//        this.carrito = carrito;
//    }
//
//
//
//    //Metodo para agregar producto
//
//
//    //Metodo para expandir el arreglo de precios si se llena
//
//    private void expandPrecios(){
//        double [] nuevoPrecios = new double[precios.length * 2];
//        for (int i = 0; i < precios.length; i++){
//            nuevoPrecios[i] = precios[i];
//        }
//        precios = nuevoPrecios;
//    }
//
//    //Metodo para obtener el precio de un producto dado su nombre
//    public  int indexOfNombre(String nombre){
//        return productos.indexOf(nombre);
//    }
//
//    //Metodo para obtener el precio de un producto dado su nombre
//    public double getPrecio(String nombre){
//        int index = indexOfNombre(nombre);
//        if(index != -1){
//            return precios[index];
//        }else {
//            return -1;
//        }
//    }
//
//    //Metodo para obtener el stock de un producto
//    public int getStock(String nombre){
//        return stock.getOrDefault(nombre,0);
//    }
//
//    //Metodo para actualizar stock
//    public void updateStock(String nombre,int newStock){
//        if (stock.containsKey(nombre)){
//            stock.put(nombre,newStock);
//        }
//    }
//
//    //Metodo para listar los productos
//    public void listProducts(){
//        if (productos.isEmpty()){
//            System.out.println("No hay productos en el inventario");
//            return;
//        }
//        System.out.println("======Inventario Actual======");
//        for (int i=0; i < productos.size();i++){
//            String producto = productos.get(i);
//            double precio = precios[i];
//            int stockActual = stock.get(producto);
//            System.out.println(i+1 +"."+producto+"---Precio:"+precio+"---Stock:"+stockActual);
//        }
//    }
//
//    //Metodo para comprar producto
//    public boolean buyProduct(String producto,int cantidad){
//        if(!stock.containsKey(producto)){
//            return false;
//        }
//        int stockActual = stock.get(producto);
//        if (cantidad > stockActual){
//            return false;
//        }
//        stock.put(producto,stockActual-cantidad);
//
//        int cantidadActual = carrito.getOrDefault(producto,0);
//        carrito.put(producto,cantidadActual + cantidad);
//
//        return true;
//    }
//
//    //Metodos producto mas caro y mas barato
//    public String productMasBarato(){
//        if(productos.isEmpty()) return "No hay productos";
//        double min = precios[0];
//        int index = 0;
//        for(int i=1;i<productos.size();i++){
//            if (precios[i]<min){
//                min = precios[i];
//                index = i;
//            }
//        }
//        return productos.get(index) + " ($" + precios[index]+")";
//    }
//    public String productMasCaro(){
//        if (productos.isEmpty()) return  "No hay productos";
//        double max = precios[0];
//        int index = 0;
//        for (int i=1;i<productos.size();i++){
//            if (precios[i]>max){
//                max = precios[i];
//                index = i;
//            }
//        }
//        return productos.get(index) + " ($" + precios[index]+")";
//    }
//
//    //Buscar producto por nombre
//    public String buscarProducto(String nombreProducto){
//        int index = indexOfNombre(nombreProducto);
//        if (index == -1){
//            return "Producto no encontrado";
//        }
//
//        return nombreProducto + " $"+precios[index] +" -Stock: "+ stock.get(nombreProducto);
//    }
//
//    //Generar ticket
//    public void generarTicket() {
//        StringBuilder ticket = new StringBuilder();
//        ticket.append("\n =====TICKET FINAL=====\n");
//        double total = 0;
//        int totalProducto = 0;
//
//        if (carrito.isEmpty()) {
//            JOptionPane.showMessageDialog(null, "No se compraron productos.");
//            return; // Salir del método si no hay productos
//        } else {
//            for (String producto : carrito.keySet()) {
//                int cantidad = carrito.get(producto);
//                int index = indexOfNombre(producto);
//                double precio = precios[index];
//                double subtotal = precio * cantidad;
//
//                ticket.append(producto).append(" x").append(cantidad).append(" = $").append(subtotal).append("\n");
//                total += subtotal;
//                totalProducto += cantidad;
//            }
//
//            ticket.append("=========================\n");
//            ticket.append("Total productos: ").append(totalProducto).append("\n");
//            ticket.append("Total a pagar: $ ").append(total).append("\n");
//            ticket.append("=========================\n");
//        }
//
//        // Mostrar todo el ticket en un solo mensaje
//        JOptionPane.showMessageDialog(null, ticket.toString(), "Ticket", JOptionPane.INFORMATION_MESSAGE);
//    }
//
//    public void limpiarCarrito(){
//        carrito.clear();
//    }
//
//    public String getInventarioTexto() {
//        if (productos.isEmpty()) {
//            return "No hay productos en el inventario.";
//        }
//
//        StringBuilder sb = new StringBuilder("====== Inventario Actual ======\n");
//        for (int i = 0; i < productos.size(); i++) {
//            String producto = productos.get(i);
//            double precio = precios[i];
//            int cantidad = stock.get(producto);
//            sb.append(i + 1).append(". ").append(producto)
//                    .append(" --- Precio: $").append(precio)
//                    .append(" --- Stock: ").append(cantidad).append("\n");
//        }
//
//        return sb.toString();
//    }





}
