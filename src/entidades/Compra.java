package entidades;

//Representa el ingreso de mercadería  
//al inventario
public class Compra extends Operacion {

    public Compra(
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
    
    //La actualización del stock
    //se realiza desde SistemaInventario
    @Override
    public String toString() {

    return "COMPRA | Producto: "
            + producto.getNombre()
            + " | Cantidad: "
            + cantidad
            + " | Responsable: "
            + usuarioResponsable.getNombre();
    }
}
