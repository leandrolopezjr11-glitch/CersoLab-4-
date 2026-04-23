public class Orden {

    private static int contadorOrdenes;
    private int idOrden;
    private Producto[] productos;
    private int contadorProductos;

    private static final int MAX_PRODUCTOS = 10;

    // Constructor
    public Orden() {
        this.idOrden = ++contadorOrdenes;
        this.productos = new Producto[MAX_PRODUCTOS];
    }

    // Agregar producto
    public void agregarProducto(Producto producto) {
        if (contadorProductos < MAX_PRODUCTOS) {
            productos[contadorProductos++] = producto;
        } else {
            System.out.println("No se pueden agregar más productos a la orden");
        }
    }

    // Calcular total
    public double calcularTotal() {
        double total = 0;
        for (int i = 0; i < contadorProductos; i++) {
            total += productos[i].getPrecio();
        }
        return total;
    }

    // Mostrar orden
    public void mostrarOrden() {
        System.out.println("Orden #" + idOrden);
        for (int i = 0; i < contadorProductos; i++) {
            System.out.println(productos[i]);
        }
        System.out.println("Total: $" + calcularTotal());
        System.out.println("---------------------");
    }
}