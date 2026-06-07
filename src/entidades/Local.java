package entidades;

public class Local {

    private int idLocal;
    private String nombre;
    private String direccion;

    public Local(int idLocal,
                 String nombre,
                 String direccion) {

        this.idLocal = idLocal;
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}