package servicios;

import entidades.*;
import java.util.ArrayList;
import java.util.List;

//En este prototipo se agrupa la lógica
//de compras, ventas, transferencias,
//control de stock y reportes.
public class SistemaInventario {

    private List<Usuario> usuarios;
    private List<Stock> stocks;
    private List<Operacion> operaciones;

    public SistemaInventario() {

        usuarios = new ArrayList<>();
        stocks = new ArrayList<>();
        operaciones = new ArrayList<>();
    }

    // =========================
    // GESTIÓN DE USUARIOS
    // =========================
    
    //Registra usuario habilitados para iniciar sesión

    public void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }
    
    //Busca un usuario válido según las credenciales ingresadas
    public Usuario iniciarSesion(String usuario,
                                 String contraseña) {

        for (Usuario u : usuarios) {

            if (u.iniciarSesion(usuario, contraseña)) {
                return u;
            }
        }

        return null;
    }

    // =========================
    // GESTIÓN DE STOCK
    // =========================
    
    //Agrega una relación producto-local con su stock inicial

    public void agregarStock(Stock stock) {
        stocks.add(stock);
    }

    public List<Stock> getStocks() {
        return stocks;
    }

    //Localiza el stock correspondiente a un producto
    //dentro de un local determinado
    public Stock buscarStock(Producto producto,
                             Local local) {

        for (Stock stock : stocks) {

            if (stock.getProducto() == producto
                    && stock.getLocal() == local) {

                return stock;
            }
        }

        return null;
    }

    // =========================
    // COMPRAS
    // =========================
   
    //Registra una compra e incrementa automáticamente
    //el stock del producto seleccionado
    public boolean registrarCompra(
            Producto producto,
            Local local,
            int cantidad,
            Usuario responsable) {

        Stock stock =
                buscarStock(producto, local);

        if (stock == null || cantidad <= 0) {
            return false;
        }

        stock.aumentar(cantidad);

        Compra compra =
        new Compra(
                operaciones.size() + 1,
                cantidad,
                responsable,
                producto);

        operaciones.add(compra);

        return true;
    }

    // =========================
    // VENTAS
    // =========================

    //Verifica stock suficiente y descuenta
    //automaticamente la cantidad vendida
    public boolean registrarVenta(
            Producto producto,
            Local local,
            int cantidad,
            Usuario responsable) {

        Stock stock =
                buscarStock(producto, local);

        if (stock == null || cantidad <= 0) {
            return false;
        }

        if (!stock.validarSuficiente(cantidad)) {
            return false;
        }

        stock.disminuir(cantidad);

        Venta venta =
        new Venta(
                operaciones.size() + 1,
                cantidad,
                responsable,
                producto);

        operaciones.add(venta);

        return true;
    }

    // =========================
    // TRANSFERENCIAS
    // =========================

    //Mueve el stock entre dos locales 
    //verificando disponibilidad en el local de origen
    public boolean registrarTransferencia(
            Producto producto,
            Local origen,
            Local destino,
            int cantidad,
            Usuario responsable) {

        Stock stockOrigen =
                buscarStock(producto, origen);

        Stock stockDestino =
                buscarStock(producto, destino);

        if (stockOrigen == null
                || stockDestino == null
                || cantidad <= 0) {

            return false;
        }

        if (!stockOrigen
                .validarSuficiente(cantidad)) {

            return false;
        }

        stockOrigen.disminuir(cantidad);
        stockDestino.aumentar(cantidad);

        Transferencia transferencia =
        new Transferencia(
                operaciones.size() + 1,
                cantidad,
                responsable,
                producto);

        operaciones.add(transferencia);

        return true;
    }

    // =========================
    // REPORTES
    // =========================

    
    
    //Genera un listado del stock actual
    //por producto y local
    public String generarReporte() {

       StringBuilder sb = new StringBuilder();

       sb.append("REPORTE ANALÍTICO DE STOCK\n\n");

       if (stocks.isEmpty()) {
       return "No hay stock registrado.";
       }
 
       for (Stock stock : stocks) {

       sb.append("Producto: ")
       .append(stock.getProducto().getNombre())
       .append("\n");

       sb.append("Local: ")
      .append(stock.getLocal().getNombre())
      .append("\n");

       sb.append("Cantidad: ")
      .append(stock.getCantidad())
      .append("\n");

      if (stock.validarBajo()) {
      sb.append("ALERTA: STOCK BAJO\n");
      }

    sb.append("----------------------\n");
    }

    return sb.toString();
    }
    
    //Genera un historial de operaciones registradas  
    //durante la ejecución del sistema
    public String generarReporteMovimientos() {

    StringBuilder sb =
            new StringBuilder();

    sb.append("MOVIMIENTOS DE INVENTARIO\n\n");

    if (operaciones.isEmpty()) {

        sb.append(
                "No existen movimientos registrados.");

        return sb.toString();
    }

    for (Operacion op : operaciones) {

        sb.append(op)
          .append("\n");
    }

    return sb.toString();
    }

    // =========================
    // ALERTAS
    // =========================

    //Identifica productos cuyo stock alcanzó
    //o quedó por debajo del mínimo
    public String generarAlertas() {

        StringBuilder sb =
                new StringBuilder();

        for (Stock stock : stocks) {

            if (stock.validarBajo()) {

                sb.append(
                        stock.getProducto()
                                .getNombre())
                        .append(" - ")
                        .append(
                                stock.getLocal()
                                        .getNombre())
                        .append("\n");
            }
        }

        return sb.toString();
    }
    
    public String consultarStock(){
    
    StringBuilder sb = new StringBuilder();

    sb.append("CONSULTA DE STOCK\n\n");

    for (Stock stock : stocks) {

    sb.append(stock.getProducto().getNombre())
      .append(" - ")
      .append(stock.getLocal().getNombre())
      .append(": ")
      .append(stock.getCantidad())
      .append("\n");
    }

    return sb.toString();
    }
}
