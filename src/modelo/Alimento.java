package modelo;

import javax.swing.*;

public class Alimento extends ProductoModelo{

    private String fechaCaducidad;

    public Alimento(String nombre, double precio, String fechaCaducidad) {
        super(nombre, precio);
        this.fechaCaducidad = fechaCaducidad;
    }

    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(String fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public String mostrarDescripcion() {
        return "Alimento →" +
                "\nNombre: " + getNombre() +
                "\nPrecio: $" + String.format("%.2f", getPrecio()) +
                "\nCaducidad: " + fechaCaducidad;
    }

}
