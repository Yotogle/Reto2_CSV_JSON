package org.example;

/**
 * Clase modelo que representa un producto.
 * Utilizada por la librería Gson para mapear los datos
 * de un objeto JSON a un objeto Java.
 */
public class Producto {

    // Atributos privados que coinciden con las claves del JSON
    private int id;
    private String nombre;
    private double precio;

    // Constructor vacío (necesario para que Gson pueda crear la instancia)
    public Producto() {
    }

    // Constructor con todos los campos
    public Producto(int id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    // Métodos Getter y Setter

    /**
     * Obtiene el identificador único del producto.
     * @return El ID del producto.
     */
    public int getId() {
        return id;
    }

    /**
     * Obtiene el nombre del producto.
     * @return El nombre del producto.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el precio del producto.
     * @return El precio del producto.
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Establece el ID del producto.
     * @param id El nuevo ID del producto.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Establece el nombre del producto.
     * @param nombre El nuevo nombre del producto.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Establece el precio del producto.
     * @param precio El nuevo precio del producto.
     */
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    /**
     * Genera una representación legible del objeto para la consola.
     * @return Una cadena con los detalles del producto.
     */
    @Override
    public String toString() {
        return "Producto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                '}';
    }
}