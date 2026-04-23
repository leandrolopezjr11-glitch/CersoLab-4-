public class Producto {

    private static int contadorProductos;
    private int idProducto;
    private String nombre;
    private double precio;

    // Constructor
    public Producto(String nombre, double precio) {
        this.idProducto = ++contadorProductos;
        this.nombre = nombre;
        this.precio = precio;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio >= 0) {
            this.precio = precio;
        }
    }

    // toString
    @Override
    public String toString() {
        return "Producto{" +
                "id=" + idProducto +
                ", nombre='" + nombre + 
                ", precio=" + precio +
                '}';
    }
}
