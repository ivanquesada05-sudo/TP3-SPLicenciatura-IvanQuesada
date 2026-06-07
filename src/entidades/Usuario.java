package entidades;

public abstract class Usuario {

    private int idUsuario;
    private String nombre;
    private String usuario;
    private String contraseña;

    public Usuario(int idUsuario, String nombre,
                   String usuario, String contraseña) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.usuario = usuario;
        this.contraseña = contraseña;
    }

    public boolean iniciarSesion(String usuario,
                                 String contraseña) {
        return this.usuario.equals(usuario)
                && this.contraseña.equals(contraseña);
    }

    public String getNombre() {
        return nombre;
    }

    public String getUsuario() {
        return usuario;
    }
}
