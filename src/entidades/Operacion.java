package entidades;

import java.util.Date;

//Clase abstracta que representa cualquier  
//operación realizada sobre el inventario
//Centraliza atributos comunes para compras, 
//ventas y transferencias

public abstract class Operacion {

    protected int idOperacion;
    protected Date fecha;
    protected int cantidad;
    protected Usuario usuarioResponsable;
    protected Producto producto;

    public Operacion(
        int idOperacion,
        int cantidad,
        Usuario usuarioResponsable,
        Producto producto) {

    this.idOperacion = idOperacion;
    this.cantidad = cantidad;
    this.usuarioResponsable = usuarioResponsable;
    this.producto = producto;

    this.fecha = new Date();
    }

    public Producto getProducto() {
    return producto;
    }

    public Date getFecha() {
    return fecha;
    }
    
    //Método que será implementado 
    //por cada tipo concreto de operación
    public abstract void registrar();
}
