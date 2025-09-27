public class Usuario {
    enum Rol {
        Administrador, Gestor, Programador
    }
    private String nombre;
    private Rol rol;

    public Usuario(String nombre, Rol rol) {
        this.nombre = nombre;
        this.rol = rol;
    }

    public String getNombre() { return nombre; }
    public Rol getRol() { return rol; }

    @Override
    public String toString() {
        return nombre + " (" + rol + ")";
    }
}
