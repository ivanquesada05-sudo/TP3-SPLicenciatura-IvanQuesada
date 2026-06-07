package entidades;

public class Producto {

    private int idProducto;
    private String nombre;
    private String categoria;
    private double precio;
    private int stockMinimo;

    public Producto(int idProducto,
                    String nombre,
                    String categoria,
                    double precio,
                    int stockMinimo) {

        this.idProducto = idProducto;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stockMinimo = stockMinimo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
