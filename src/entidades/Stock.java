package entidades;

//Gestiona la cantidad disponible  
//de un producto dentro de un local determinado
public class Stock {

    private Producto producto;
    private Local local;
    private int cantidad;
    
    public Stock(Producto producto,
                 Local local,
                 int cantidad) {

        this.producto = producto;
        this.local = local;
        this.cantidad = cantidad;
    }

    //Incrementa el stock luego de una compra
    public void aumentar(int cantidad) {
        this.cantidad += cantidad;
    }

    //Reduce el stock luego de una venta o transferencia
    public void disminuir(int cantidad) {
        this.cantidad -= cantidad;
    }

    //Verifica disponibilidad antes de realizar 
    //una operación
    public boolean validarSuficiente(int cantidad) {
        return this.cantidad >= cantidad;
    }

    //Determina si el stock alcanzó el mínimo
    //definido
    public boolean validarBajo() {
        return this.cantidad <= producto.getStockMinimo();
    }

    public Producto getProducto() {
        return producto;
    }

    public Local getLocal() {
        return local;
    }

    public int getCantidad() {
        return cantidad;
    }

    @Override
    public String toString() {

        return producto.getNombre()
                + " | "
                + local.getNombre()
                + " | "
                + cantidad;
    }
}
