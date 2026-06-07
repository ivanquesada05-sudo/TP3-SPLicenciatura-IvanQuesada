package entidades;

//Representa el movimiento de productos 
//entre dos locales
public class Transferencia extends Operacion {

    public Transferencia(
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

    return "TRANSFERENCIA | Producto: "
            + producto.getNombre()
            + " | Cantidad: "
            + cantidad
            + " | Responsable: "
            + usuarioResponsable.getNombre();
    }
}