
    import java.util.Scanner;

    public class Main {
        public static void main(String[] args) {
            Sistema sistema = new Sistema();

            // --- Inicializamos con algunos usuarios ---
            sistema.crearUsuario("admin", Usuario.Rol.Administrador); // administrador fijo
            sistema.crearUsuario("ana", Usuario.Rol.Gestor);
            sistema.crearUsuario("luis", Usuario.Rol.Programador);

            Scanner sc = new Scanner(System.in);
            System.out.print("Introduce tu nombre de usuario: ");
            String nombre = sc.nextLine();

           Usuario usuario = sistema.buscarUsuario(nombre);
            if (usuario == null) {
                System.out.println("Usuario no encontrado. Saliendo...");
                return;
            }

            // Menús según rol
            switch (usuario.getRol()) {
                case Administrador -> menuAdministrador(sistema, sc);
                case Gestor -> menuGestor(sistema, sc, usuario);
                case Programador -> menuProgramador(sistema, sc, usuario);
            }
        }

        private static void menuAdministrador(Sistema sistema, Scanner sc) {
            int opcion;
            do {
                System.out.println("\n--- MENÚ ADMINISTRADOR ---");
                System.out.println("1. Crear usuario");
                System.out.println("2. Eliminar usuario");
                System.out.println("3. Listar usuarios");
                System.out.println("0. Salir");
                System.out.print("Elige opción: ");
                opcion = sc.nextInt(); sc.nextLine();

                switch (opcion) {
                    case 1 -> {
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();
                        System.out.print("Rol (Administrador, Gestor, Programador): ");
                        Usuario.Rol rol = Usuario.Rol.valueOf(sc.nextLine());
                        sistema.crearUsuario(nombre, rol);
                    }
                    case 2 -> {
                        System.out.print("Nombre a eliminar: ");
                        String nombre = sc.nextLine();
                        sistema.eliminarUsuario(nombre);
                    }
                    case 3 -> sistema.listarUsuarios();
                }
            } while (opcion != 0);
        }

        private static void menuGestor(Sistema sistema, Scanner sc, Usuario gestor) {
            int opcion;
            do {
                System.out.println("\n--- MENÚ GESTOR ---");
                System.out.println("1. Crear proyecto");
                System.out.println("2. Listar mis proyectos");
                System.out.println("3. Listar programadores");
                System.out.println("0. Salir");
                System.out.print("Elige opción: ");
                opcion = sc.nextInt(); sc.nextLine();

                switch (opcion) {
                    case 1 -> {
                        System.out.print("Nombre del proyecto: ");
                        String nombre = sc.nextLine();
                        sistema.crearProyecto(nombre, gestor);
                    }
                    case 2 -> sistema.listarProyectosDeGestor(gestor);
                    case 3 -> sistema.listarProgramadores();
                }
            } while (opcion != 0);
        }

        private static void menuProgramador(Sistema sistema, Scanner sc, Usuario prog) {
            System.out.println("\n--- MENÚ PROGRAMADOR ---");
            System.out.println("En tu parte aún no implementado :)");
        }
    }


