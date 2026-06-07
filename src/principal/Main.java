package principal;

import entidades.*;
import interfaz.*;
import servicios.*;
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        boolean continuar = true;

        while (continuar) {

            SistemaInventario sistema =
                    new SistemaInventario();

            Encargado encargado =
                    new Encargado(
                            1,
                            "Administrador",
                            "admin",
                            "123");

            Empleado empleado =
                    new Empleado(
                            2,
                            "Juan",
                            "empleado",
                            "123");

            sistema.agregarUsuario(encargado);
            sistema.agregarUsuario(empleado);

            Producto lapiz =
                    new Producto(
                            1,
                            "Lapiz",
                            "Utiles",
                            100,
                            10);

            Producto cuaderno =
                    new Producto(
                            2,
                            "Cuaderno",
                            "Papeleria",
                            500,
                            5);

            Local centro =
                    new Local(
                            1,
                            "Centro",
                            "San Martin 123");

            Local norte =
                    new Local(
                            2,
                            "Norte",
                            "Belgrano 456");

            sistema.agregarStock(
                    new Stock(
                            lapiz,
                            centro,
                            50));

            sistema.agregarStock(
                    new Stock(
                            lapiz,
                            norte,
                            20));

            sistema.agregarStock(
                    new Stock(
                            cuaderno,
                            centro,
                            15));

            sistema.agregarStock(
                    new Stock(
                            cuaderno,
                            norte,
                            10));

            String usuarioIngresado =
                    JOptionPane.showInputDialog(
                            "Usuario:");

            if (usuarioIngresado == null) {
                break;
            }

            String contraseñaIngresada =
                    JOptionPane.showInputDialog(
                            "Contraseña:");

            if (contraseñaIngresada == null) {
                break;
            }

            Usuario usuario =
                    sistema.iniciarSesion(
                            usuarioIngresado,
                            contraseñaIngresada);

            if (usuario == null) {

                JOptionPane.showMessageDialog(
                        null,
                        "Usuario o contraseña incorrectos");

                continue;
            }

            JOptionPane.showMessageDialog(
                    null,
                    "Bienvenido "
                            + usuario.getNombre());

            MenuGUI menu =
                    new MenuGUI(
                            sistema,
                            usuario,
                            lapiz,
                            cuaderno,
                            centro,
                            norte);

            menu.mostrarMenu();

            if (!menu.isCerrarSesion()) {
                continuar = false;
            }
        }
    }
}