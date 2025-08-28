import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        try (Scanner sc = new Scanner(System.in)) {
            int opcion;

            do {
                System.out.println("1. Registrar Libro");
                System.out.println("2. Registrar Usuario");
                System.out.println("3. Prestar Libro");
                System.out.println("4. Devolver Libro");
                System.out.println("5. Mostrar Libros Disponibles");
                System.out.println("6. Mostrar Usuarios");
                System.out.println("7. Mostrar Historial de Prestamos");
                System.out.println("0. Salir");
                opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {
                    case 1:
                        System.out.println("Titulo:");
                        String titulo = sc.nextLine();
                        System.out.println("Autor:");
                        String autor = sc.nextLine();
                        System.out.println("Codigo:");
                        String codigo = sc.nextLine();
                        biblioteca.registrarLibro(new Libro(titulo, autor, codigo));
                        break;
                    case 2:
                        System.out.println("Nombre:");
                        String nombre = sc.nextLine();
                        System.out.println("ID Usuario:");
                        String id = sc.nextLine();
                        biblioteca.registrarUsuario(new Usuario(nombre, id));
                        break;
                    case 3:
                        System.out.println("Codigo del libro:");
                        String codPrestamo = sc.nextLine();
                        System.out.println("ID Usuario:");
                        String idPrestamo = sc.nextLine();
                        biblioteca.prestarLibro(codPrestamo, idPrestamo);
                        break;
                    case 4:
                        System.out.println("Codigo del libro:");
                        String codDev = sc.nextLine();
                        System.out.println("ID Usuario:");
                        String idDev = sc.nextLine();
                        biblioteca.devolverLibro(codDev, idDev);
                        break;
                    case 5:
                        biblioteca.mostrarLibrosDisponibles();
                        break;
                    case 6:
                        biblioteca.mostrarUsuarios();
                        break;
                    case 7:
                        biblioteca.mostrarHistorialPrestamos();
                        break;
                }
            } while (opcion != 0);
        }
    }
}
