import java.util.List;
import java.util.ArrayList;

public class Sistema {

    private List<Usuario> usuarios = new ArrayList<>();
    private List<Proyecto> proyectos = new ArrayList<>();

    public void crearUsuario(String nombre, Usuario.Rol rol) {
        usuarios.add(new Usuario(nombre, rol));
    }
    public void eliminarUsuario(String nombre) {
        usuarios.removeIf(u -> u.getNombre().equalsIgnoreCase(nombre));
    }

    public void listarUsuarios() {
        System.out.println("Usuarios del sistema:");
        for (Usuario u : usuarios) {
            System.out.println(" - " + u);
        }
    }

    // --- GESTOR ---
    public void crearProyecto(String nombre, Usuario gestor) {
        if (gestor.getRol() == Usuario.Rol.Gestor) {
            proyectos.add(new Proyecto(nombre, gestor));
        } else {
            System.out.println("Error: solo un GESTOR puede crear proyectos.");
        }
    }

    public void listarProyectosDeGestor(Usuario gestor) {
        System.out.println("Proyectos de " + gestor.getNombre() + ":");
        for (Proyecto p : proyectos) {
            if (p.getGestor().equals(gestor)) {
                System.out.println(" - " + p.getNombre());
            }
        }
    }

    public void listarProgramadores() {
        System.out.println("Usuarios con rol PROGRAMADOR:");
        for (Usuario u : usuarios) {
            if (u.getRol() == Usuario.Rol.Programador) {
                System.out.println(" - " + u.getNombre());
            }
        }
    }
    public Usuario buscarUsuario(String nombre) {
        for (Usuario u : usuarios) {
            if (u.getNombre().equalsIgnoreCase(nombre)) {
                return u;
            }
        }
        return null; // si no lo encuentra
    }

}
