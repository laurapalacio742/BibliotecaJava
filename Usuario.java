import java.util.ArrayList;

public class Usuario {
    String nombre;
    String idUsuario;
    ArrayList<Libro> librosPrestados = new ArrayList<>();

    public Usuario(String nombre, String idUsuario) {
        this.nombre = nombre;
        this.idUsuario = idUsuario;
    }

    public void mostrarDatos() {
        System.out.println("Usuario: " + nombre + ", ID: " + idUsuario);
    }

    public void agregarPrestamo(Libro libro) {
        if (librosPrestados.size() < 3) {
            librosPrestados.add(libro);
        } else {
            System.out.println("El usuario ya tiene 3 libros prestados.");
        }
    }

    public void devolverLibro(Libro libro) {
        librosPrestados.remove(libro);
    }
}
