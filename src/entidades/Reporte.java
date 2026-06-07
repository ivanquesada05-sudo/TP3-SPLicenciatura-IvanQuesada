package entidades;

import java.util.List;

//Genera reportes simples utilizados
//para visualizar el estado de inventario
public class Reporte {

    //Construye un reporte de stock
    //agrupado por produco y local
    public String generarStockPorLocal(
            List<Stock> stocks) {

        StringBuilder sb =
                new StringBuilder();

        for (Stock s : stocks) {

            sb.append(s)
              .append("\n");
        }

        return sb.toString();
    }
}