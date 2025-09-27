import java.util.ArrayList;
import java.util.List;
public class Proyecto {
    enum Rol {
        Administrador, Gestor, Programador
    }
    private String nombre;
    private Usuario Gestor;
    private List<Usuario> programadores;

    public Proyecto(String nombre, Usuario gestor) {
        this.nombre = nombre;
        this.Gestor = gestor;
        this.programadores = new ArrayList<>();
    }
    public String getNombre() { return nombre; }
    public Usuario getGestor() { return Gestor; }
    public List<Usuario> getProgramadores() { return programadores; }

    @Override
    public String toString() {
        return "Proyecto: " + nombre + " (Gestor: " + Gestor.getNombre() + ")";
    }
}
