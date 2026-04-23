public class App {
    public static void main(String[] args) {

        Producto p1 = new Producto("Remera", 5000);
        Producto p2 = new Producto("Pantalón", 12000);
        Producto p3 = new Producto("Zapatillas", 20000);
        Producto p4 = new Producto("Soquetes", 29800);

        Orden orden1 = new Orden();

        orden1.agregarProducto(p1);
        orden1.agregarProducto(p2);
        orden1.agregarProducto(p3);
        orden1.agregarProducto(p4);

        orden1.mostrarOrden();
    }
}