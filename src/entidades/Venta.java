package entidades;

//Representa una venta realizada
//Requiere verificar stock disponible
public class Venta extends Operacion {

    public Venta(
        int idOperacion,
        int cantidad,
        Usuario usuarioResponsable,
        Producto producto) {

    super(
            idOperacion,
            cantidad,
            usuarioResponsable,
            producto);
    }

    @Override
    public void registrar() {

    }
    
    //La lógica se ejecuta desde SistemaInventario
    @Override
    public String toString() {

    return "VENTA | Producto: "
            + producto.getNombre()
            + " | Cantidad: "
            + cantidad
            + " | Responsable: "
            + usuarioResponsable.getNombre();
    }
}
