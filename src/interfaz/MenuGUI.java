package interfaz;


import entidades.*;
import servicios.*;
import javax.swing.JOptionPane;

//Interfaz gráfica del sistema.
//Presenta diferentes opciones según
//el rol autenticado
public class MenuGUI {

    private SistemaInventario sistema;
    private Usuario usuario;

    private Producto lapiz;
    private Producto cuaderno;

    private Local centro;
    private Local norte;
    
    private boolean cerrarSesion;

    public MenuGUI(
            SistemaInventario sistema,
            Usuario usuario,
            Producto lapiz,
            Producto cuaderno,
            Local centro,
            Local norte) {

        this.sistema = sistema;
        this.usuario = usuario;

        this.lapiz = lapiz;
        this.cuaderno = cuaderno;

        this.centro = centro;
        this.norte = norte;
        
        this.cerrarSesion = false;
    }

    public void mostrarMenu() {

        if (usuario instanceof Encargado) {
            menuEncargado();
        } else {
            menuEmpleado();
        }
    }

    
    private void mostrarMovimientos() {

    JOptionPane.showMessageDialog(
            null,
            sistema.generarReporteMovimientos());
    }
    
    
    
    //Menú disponible para encargados.
    private void menuEncargado() {

        int opcion;

        do {

            try {

                opcion = Integer.parseInt(
                        JOptionPane.showInputDialog(
                                """
                                MENÚ ENCARGADO

                                1 - Registrar Compra
                                2 - Registrar Transferencia
                                3 - Consultar Stock
                                4 - Generar Reporte de Stock
                                5 - Ver Alertas 
                                6 - Reporte de movimientos
                                7 - Cerrar Sesión
                                0 - Salir del sistema
                                """));

                switch (opcion) {

                    case 1 -> registrarCompra();

                    case 2 -> registrarTransferencia();

                    case 3 -> mostrarStock();

                    case 4 -> mostrarReporte();

                    case 5 -> mostrarAlertas();
                    
                    case 6 -> mostrarMovimientos();
                    
                    case 7 -> { cerrarSesion = true;
                                opcion = 0;}
                    
                    case 0 -> JOptionPane.showMessageDialog(
                            null,
                            "Sistema finalizado");

                    default -> JOptionPane.showMessageDialog(
                            null,
                            "Opción inválida");
                }

            } catch (Exception e) {

                opcion = -1;

                JOptionPane.showMessageDialog(
                        null,
                        "Debe ingresar un número");
            }

        } while (opcion != 0);
    }

    //Menú disponible para empleados.
    private void menuEmpleado() {

        int opcion;

        do {

            try {

                opcion = Integer.parseInt(
                        JOptionPane.showInputDialog(
                                """
                                MENÚ EMPLEADO

                                1 - Registrar Venta
                                2 - Consultar Stock
                                3 - Ver Alertas
                                4 - Cerrar Sesión
                                0 - Salir del Sistema
                                """));

                switch (opcion) {

                    case 1 -> registrarVenta();

                    case 2 -> mostrarStock();

                    case 3 -> mostrarAlertas();
                    
                    case 4 -> {
                         cerrarSesion = true;
                         opcion = 0;}

                    case 0 -> JOptionPane.showMessageDialog(
                            null,
                            "Sistema finalizado");

                    default -> JOptionPane.showMessageDialog(
                            null,
                            "Opción inválida");
                }

            } catch (Exception e) {

                opcion = -1;

                JOptionPane.showMessageDialog(
                        null,
                        "Debe ingresar un número");
            }

        } while (opcion != 0);
    }

    //Compra de mercadería.
    private void registrarCompra() {

    try {

        Producto producto =
                seleccionarProducto();

        Local local =
                seleccionarLocal();

        if (producto == null || local == null) {

            JOptionPane.showMessageDialog(
                    null,
                    "Selección inválida");

            return;
        }

        int cantidad = Integer.parseInt(
                JOptionPane.showInputDialog(
                        "Cantidad a comprar:"));

        boolean resultado =
                sistema.registrarCompra(
                        producto,
                        local,
                        cantidad,
                        usuario);

        JOptionPane.showMessageDialog(
                null,
                resultado
                        ? "Compra registrada correctamente"
                        : "Error al registrar compra");

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                null,
                "Cantidad inválida");
    }
}

    //Venta de mercadería.
    private void registrarVenta() {

    try {

        Producto producto =
                seleccionarProducto();

        Local local =
                seleccionarLocal();

        if (producto == null || local == null) {

            JOptionPane.showMessageDialog(
                    null,
                    "Selección inválida");

            return;
        }

        int cantidad = Integer.parseInt(
                JOptionPane.showInputDialog(
                        "Cantidad a vender:"));

        boolean resultado =
                sistema.registrarVenta(
                        producto,
                        local,
                        cantidad,
                        usuario);

        JOptionPane.showMessageDialog(
                null,
                resultado
                        ? "Venta registrada correctamente"
                        : "Stock insuficiente o datos inválidos");

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                null,
                "Cantidad inválida");
    }
}

    //Transferencia entre locales.
    private void registrarTransferencia() {

    try {

        Producto producto =
                seleccionarProducto();

        JOptionPane.showMessageDialog(
                null,
                "Seleccione Local Origen");

        Local origen =
                seleccionarLocal();

        JOptionPane.showMessageDialog(
                null,
                "Seleccione Local Destino");

        Local destino =
                seleccionarLocal();

        if (producto == null
                || origen == null
                || destino == null) {

            JOptionPane.showMessageDialog(
                    null,
                    "Selección inválida");

            return;
        }

        if (origen == destino) {

            JOptionPane.showMessageDialog(
                    null,
                    "Origen y destino no pueden ser iguales");

            return;
        }

        int cantidad = Integer.parseInt(
                JOptionPane.showInputDialog(
                        "Cantidad a transferir:"));

        boolean resultado =
                sistema.registrarTransferencia(
                        producto,
                        origen,
                        destino,
                        cantidad,
                        usuario);

        JOptionPane.showMessageDialog(
                null,
                resultado
                        ? "Transferencia realizada correctamente"
                        : "Error en transferencia");

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                null,
                "Cantidad inválida");
    }
}

    //Consulta de stock.
    private void mostrarStock() {

        JOptionPane.showMessageDialog(
                null,
                sistema.consultarStock());
    }

    //Reporte de stock.
    private void mostrarReporte() {

        JOptionPane.showMessageDialog(
                null,
                sistema.generarReporte());
    }

    //Productos con stock bajo.
    private void mostrarAlertas() {

        String alertas =
                sistema.generarAlertas();

        if (alertas.isEmpty()) {

            alertas =
                    "No existen alertas de stock.";
        }

        JOptionPane.showMessageDialog(
                null,
                alertas);
    }
    
    private Producto seleccionarProducto() {

    String opcion = JOptionPane.showInputDialog(
            """
            Seleccione producto:

            1 - Lápiz
            2 - Cuaderno
            """);

    if (opcion == null) {
        return null;
    }

    return switch (opcion) {
        case "1" -> lapiz;
        case "2" -> cuaderno;
        default -> null;
    };
}

    private Local seleccionarLocal() {

    String opcion = JOptionPane.showInputDialog(
            """
            Seleccione local:

            1 - Centro
            2 - Norte
            """);

        if (opcion == null) {
        return null;
        }

       return switch (opcion) {
              case "1" -> centro;
              case "2" -> norte;
              default -> null;
        };
    }

    public boolean isCerrarSesion() {
           return cerrarSesion;
    }
}

